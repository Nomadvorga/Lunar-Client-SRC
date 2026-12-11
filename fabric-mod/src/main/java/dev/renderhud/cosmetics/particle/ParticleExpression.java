package dev.renderhud.cosmetics.particle;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/** Numeric particle Molang dialect, recovered from the HRRIHIO... particle package.
 * This dialect has different precedence/variable/statement rules from Gecko's Molang API. */
public final class ParticleExpression {
    public record Context(Map<String, Double> variables, ParticleRandom random) {
        public double get(String name) { return variables.getOrDefault(name, 0d); }
    }
    private interface Node { double get(Context context); }
    private final Node node;
    private final String source;
    private final Set<String> variables;
    private ParticleExpression(Node node, String source, Set<String> variables) {
        this.node = node; this.source = source; this.variables = Set.copyOf(variables);
    }
    public String source() { return source; }
    public Set<String> variables() { return variables; }
    public double evaluate(Context context) { return node.get(context); }
    public static ParticleExpression constant(double value) { return new ParticleExpression(c -> value, Double.toString(value), Set.of()); }
    public static ParticleExpression decode(JsonElement value) {
        if (value == null || !value.isJsonPrimitive()) return constant(0);
        if (value.getAsJsonPrimitive().isNumber()) return constant(value.getAsDouble());
        String text = value.getAsString();
        // The original JSON adapter tries Float.parseFloat for string constants, but uses double for JSON numbers.
        try { return constant(Float.parseFloat(text)); }
        catch (NumberFormatException expression) { return compile(text); }
    }
    public static ParticleExpression compile(String source) {
        Set<String> variables = new LinkedHashSet<>();
        List<Node> statements = new ArrayList<>();
        for (String piece : source.toLowerCase(Locale.ROOT).trim().split(";")) {
            String statement = piece.trim();
            if (statement.isEmpty()) continue;
            if (statement.startsWith("return ")) statement = statement.substring(7);
            String assignment = null;
            var matcher = ASSIGNMENT.matcher(statement);
            if (matcher.matches()) { assignment = matcher.group(1); statement = matcher.group(2); variables.add(assignment); }
            Parser parser = new Parser(statement, variables);
            Node value = parser.expression();
            parser.space();
            if (parser.at != statement.length()) throw parser.error("Unsupported syntax");
            if (assignment == null) statements.add(value);
            else { String name = assignment; statements.add(c -> { double v = value.get(c); c.variables.put(name, v); return v; }); }
        }
        if (statements.isEmpty()) throw new IllegalArgumentException("Molang expression cannot be blank");
        // Original statement list evaluates all statements, including those following return.
        return new ParticleExpression(c -> { double v = 0; for (Node n : statements) v = n.get(c); return v; }, source, variables);
    }
    private static final Pattern ASSIGNMENT = Pattern.compile("([a-z_][a-z_0-9.]*)\\s*=\\s*(?!=)(.+)");
    static boolean equal(double a, double b) { return Math.abs(a - b) < 1e-5; }
    static boolean truth(double a) { return !equal(a, 0); }
    private static double bool(boolean value) { return value ? 1 : 0; }

    private static final class Parser {
        final String text;
        final Set<String> variables;
        int at;
        Parser(String text, Set<String> variables) { this.text = text; this.variables = variables; }
        IllegalArgumentException error(String message) { return new IllegalArgumentException(message + " at " + at + " in particle Molang: " + text); }
        void space() { while (at < text.length() && Character.isWhitespace(text.charAt(at))) at++; }
        boolean take(String token) { space(); if (!text.startsWith(token, at)) return false; at += token.length(); return true; }
        void require(String token) { if (!take(token)) throw error("Expected " + token); }
        Node expression() {
            Node condition = binary(0);
            if (!take("?")) return condition;
            Node yes = expression(); require(":"); Node no = expression();
            return c -> truth(condition.get(c)) ? yes.get(c) : no.get(c);
        }
        // Original particle operator priorities: +-=1, */%=2, ^=3, every comparison and logical op=5.
        private static final String[][] OPS = {{"+", "-"}, {"*", "/", "%"}, {"^"}, {"&&", "||", ">=", "<=", "==", "!=", ">", "<"}};
        Node binary(int level) {
            if (level == OPS.length) return unary();
            Node left = binary(level + 1);
            while (true) {
                String op = null;
                for (String candidate : OPS[level]) if (take(candidate)) { op = candidate; break; }
                if (op == null) return left;
                Node a = left, b = binary(level + 1);
                left = operation(op, a, b);
            }
        }
        Node unary() {
            if (take("-")) { Node v = unary(); return c -> -v.get(c); }
            if (take("!")) { Node v = unary(); return c -> bool(!truth(v.get(c))); }
            if (take("(")) { Node v = expression(); require(")"); return v; }
            space();
            int start = at;
            if (at < text.length() && (Character.isDigit(text.charAt(at)) || text.charAt(at) == '.')) {
                while (at < text.length() && (Character.isDigit(text.charAt(at)) || text.charAt(at) == '.')) at++;
                if (at < text.length() && text.charAt(at) == 'e') {
                    at++; if (at < text.length() && (text.charAt(at) == '-' || text.charAt(at) == '+')) at++;
                    while (at < text.length() && Character.isDigit(text.charAt(at))) at++;
                }
                double value = Double.parseDouble(text.substring(start, at)); return c -> value;
            }
            while (at < text.length() && (Character.isLetterOrDigit(text.charAt(at)) || "_.".indexOf(text.charAt(at)) >= 0)) at++;
            if (start == at) throw error("Expected value");
            String name = text.substring(start, at);
            if (!take("(")) { variables.add(name); return c -> c.get(name); }
            List<Node> args = new ArrayList<>();
            if (!take(")")) { do { args.add(expression()); } while (take(",")); require(")"); }
            int count = switch (name) {
                case "math.abs", "math.ceil", "math.cos", "math.exp", "math.floor", "math.ln", "math.round", "math.sin", "math.sqrt", "math.trunc", "math.hermite_blend" -> 1;
                case "math.min", "math.max", "math.mod", "math.pow" -> 2;
                case "math.clamp", "math.lerp", "math.lerprotate" -> 3;
                case "math.random" -> 0;
                default -> throw error("Unsupported function " + name);
            };
            if (args.size() < count) throw error("Too few arguments for " + name);
            return c -> function(name, args, c);
        }
    }
    private static Node operation(String op, Node a, Node b) {
        return c -> {
            // Original binary nodes evaluate both operands, even logical operands.
            double x = a.get(c), y = b.get(c);
            return switch (op) {
                case "+" -> x + y; case "-" -> x - y; case "*" -> x * y;
                case "/" -> x / (y == 0 ? 1 : y); case "%" -> x % y; case "^" -> Math.pow(x, y);
                case "&&" -> bool(x != 0 && y != 0); case "||" -> bool(x != 0 || y != 0);
                case "==" -> bool(equal(x,y)); case "!=" -> bool(!equal(x,y));
                case "<" -> bool(x < y); case "<=" -> bool(x <= y); case ">" -> bool(x > y); case ">=" -> bool(x >= y);
                default -> throw new AssertionError(op);
            };
        };
    }
    private static double function(String name, List<Node> args, Context c) {
        if (name.equals("math.random")) {
            double v = args.size() >= 3 ? c.random.seededDouble((long)args.get(2).get(c)) : c.random.nextDouble();
            if (args.size() >= 2) { double a = args.get(0).get(c), b = args.get(1).get(c); return v * (Math.max(a,b)-Math.min(a,b)) + Math.min(a,b); }
            return args.isEmpty() ? v : v * args.get(0).get(c);
        }
        double a = args.get(0).get(c);
        return switch (name) {
            case "math.abs" -> Math.abs(a); case "math.ceil" -> Math.ceil(a); case "math.floor" -> Math.floor(a);
            case "math.cos" -> Math.cos(a / 180 * Math.PI); case "math.sin" -> Math.sin(a / 180 * Math.PI);
            case "math.exp" -> Math.exp(a); case "math.ln" -> Math.log(a); case "math.sqrt" -> Math.sqrt(a);
            case "math.round" -> Math.round(a); case "math.trunc" -> a < 0 ? Math.ceil(a) : Math.floor(a);
            case "math.hermite_blend" -> 3.0 * a * a - 2.0 * a * a * a;
            case "math.min" -> Math.min(a,args.get(1).get(c)); case "math.max" -> Math.max(a,args.get(1).get(c));
            case "math.mod" -> a % args.get(1).get(c); case "math.pow" -> Math.pow(a,args.get(1).get(c));
            case "math.clamp" -> { double lo=args.get(1).get(c), hi=args.get(2).get(c); yield a < lo ? lo : a > hi ? hi : a; }
            case "math.lerp" -> { double b=args.get(1).get(c); yield a + (b-a)*args.get(2).get(c); }
            case "math.lerprotate" -> {
                double b=wrap(args.get(1).get(c)), t=args.get(2).get(c); a=wrap(a);
                double delta=a-b;
                if (delta > 180 || delta < -180) b=a+Math.copySign(360-Math.abs(delta),delta);
                yield a+(b-a)*t;
            }
            default -> throw new AssertionError(name);
        };
    }
    private static double wrap(double value) { value %= 360; if(value>=180)value-=360; if(value< -180)value+=360; return value; }
}
