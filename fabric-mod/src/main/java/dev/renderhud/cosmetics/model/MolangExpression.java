package dev.renderhud.cosmetics.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Numeric statements recovered from the embedded com.eliotlash.molang parser/evaluator.
 * Mutable variables require an explicit Session; Lunar bodies come from the frozen functions.molang.
 * Missing queries and unsupported functions fail explicitly, rather than becoming zero.
 */
public final class MolangExpression {
    /** Native world operation recovered for lunar.get_light_level; flags retain original argument order. */
    @FunctionalInterface
    public interface LightLevels { double abovePlayer(boolean firstFlag, boolean secondFlag); }

    @FunctionalInterface
    public interface Queries {
        /** Receives a canonical full name, for example query.is_in_gui. */
        double get(String name);

        /** Original operation reads the block above the player, or 15 when world/player is absent. */
        default double lightLevel(boolean firstFlag, boolean secondFlag) {
            throw new UnsupportedOperationException("Missing Molang function input: lunar.get_light_level");
        }

        /** Nullable access is used only by the recovered ?? operator. */
        default Double find(String name) {
            try { return get(name); }
            catch (UnsupportedOperationException missing) {
                if (String.valueOf(missing.getMessage()).startsWith("Missing Molang query:")) return null;
                throw missing;
            }
        }

        static Queries of(Map<String, ? extends Number> values) {
            Map<String, Double> copy = new LinkedHashMap<>();
            values.forEach((key, value) -> copy.put(canonicalQuery(key), finite(value.doubleValue())));
            return name -> {
                Double value = copy.get(canonicalQuery(name));
                if (value == null) throw new UnsupportedOperationException("Missing Molang query: " + name);
                return value;
            };
        }

        static Queries preview(boolean inGui, boolean slimModel) {
            return of(Map.of("query.is_in_gui", inGui ? 1 : 0, "query.is_slim_model", slimModel ? 1 : 0));
        }

        static Queries of(Map<String, ? extends Number> values, LightLevels lights) {
            Queries variables = of(values); Objects.requireNonNull(lights);
            return new Queries() {
                @Override public double get(String name) { return variables.get(name); }
                @Override public double lightLevel(boolean firstFlag, boolean secondFlag) {
                    return finite(lights.abovePlayer(firstFlag, secondFlag));
                }
            };
        }
    }

    /** Additive context API; existing Queries lambdas remain valid. One session per cosmetic instance. */
    public interface MutableQueries extends Queries { void assign(String name, double value); }

    public static final class Session implements MutableQueries {
        private final Map<String, Double> variables = new LinkedHashMap<>();
        private Queries inputs;
        public Session(Queries inputs) { inputs(inputs); }
        public void inputs(Queries inputs) { this.inputs = Objects.requireNonNull(inputs); }
        public void clear() { variables.clear(); }
        @Override public double lightLevel(boolean firstFlag, boolean secondFlag) { return inputs.lightLevel(firstFlag, secondFlag); }
        @Override public double get(String name) {
            String key = canonicalQuery(name);
            if (variables.containsKey(key)) return variables.get(key);
            if (key.startsWith("variable.") || key.startsWith("temp.")) return 0;
            return inputs.get(key);
        }
        @Override public Double find(String name) {
            String key = canonicalQuery(name);
            if (variables.containsKey(key)) return variables.get(key);
            if (key.startsWith("variable.") || key.startsWith("temp.")) return null;
            return inputs.find(key);
        }
        @Override public void assign(String name, double value) {
            String key = canonicalQuery(name);
            if (!key.startsWith("variable.") && !key.startsWith("temp."))
                throw new UnsupportedOperationException("Assignment to external Molang input: " + name);
            variables.put(key, finite(value));
        }
    }

    private static final class Evaluation implements MutableQueries {
        private final Queries inputs;
        private final Map<String, Double> temporary = new LinkedHashMap<>();
        Evaluation(Queries inputs) { this.inputs = inputs; }
        @Override public double lightLevel(boolean firstFlag, boolean secondFlag) { return inputs.lightLevel(firstFlag, secondFlag); }
        @Override public double get(String name) {
            return temporary.containsKey(name) ? temporary.get(name) : inputs.get(name);
        }
        @Override public Double find(String name) {
            return temporary.containsKey(name) ? temporary.get(name) : inputs.find(name);
        }
        @Override public void assign(String name, double value) {
            if (inputs instanceof MutableQueries mutable) mutable.assign(name, value);
            else if (name.startsWith("temp.")) temporary.put(name, finite(value));
            else throw new UnsupportedOperationException("Persistent Molang assignment requires Session: " + name);
        }
    }

    /** Arguments are evaluated before replacing the function scope; temp/variable state stays shared. */
    private record FunctionScope(Queries caller, Map<String, Double> arguments) implements MutableQueries {
        @Override public double get(String name) {
            return arguments.containsKey(name) ? arguments.get(name) : caller.get(name);
        }
        @Override public Double find(String name) {
            return arguments.containsKey(name) ? arguments.get(name) : caller.find(name);
        }
        @Override public void assign(String name, double value) { ((MutableQueries)caller).assign(name, value); }
        @Override public double lightLevel(boolean a, boolean b) { return caller.lightLevel(a, b); }
    }
    private static final Map<String, MolangExpression> HELPERS = new java.util.concurrent.ConcurrentHashMap<>();

    private static MolangExpression helper(String name, MolangFunctions.Definition definition) {
        MolangExpression existing = HELPERS.get(name);
        if (existing != null) return existing;
        MolangExpression compiled = compile(definition.body(), true);
        MolangExpression raced = HELPERS.putIfAbsent(name, compiled);
        return raced == null ? compiled : raced;
    }

    private record Access(String name) implements Node {
        @Override public double evaluate(Queries queries) { return finite(queries.get(name)); }
    }
    private static final class ReturnValue extends RuntimeException {
        final double value;
        ReturnValue(double value) { super(null, null, false, false); this.value = value; }
    }

    private interface Node { double evaluate(Queries queries); }
    private static final Pattern NUMBER = Pattern.compile("(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)(?:[eE][+-]?[0-9]+)?");
    private static final Pattern VARIABLE = Pattern.compile("(?:query|context|temp|variable|option|lunar)\\.[a-z_][a-z_0-9]*");
    private final String source;
    private final Node node;
    private final Set<String> queries;
    private final Set<String> functions;

    private MolangExpression(String source, Node node, Set<String> queries, Set<String> functions) {
        this.source = source;
        this.node = node;
        this.queries = Collections.unmodifiableSet(new LinkedHashSet<>(queries));
        this.functions = Collections.unmodifiableSet(new LinkedHashSet<>(functions));
    }

    public static MolangExpression compile(String source) {
        return compile(source, false);
    }

    private static MolangExpression compile(String source, boolean functionBody) {
        Objects.requireNonNull(source);
        if (source.length() > 16_384) throw new IllegalArgumentException("Molang expression exceeds adapter limit");
        Parser parser = new Parser(source, functionBody);
        Node node = parser.statements(false, 0);
        parser.space();
        if (parser.at != source.length()) throw parser.error("Unsupported trailing syntax");
        return new MolangExpression(source, node, parser.queries, parser.functions);
    }

    public String source() { return source; }
    public Set<String> queries() { return queries; }
    public Set<String> functions() { return functions; }
    public double evaluate(Queries queries) {
        try { return finite(node.evaluate(new Evaluation(Objects.requireNonNull(queries)))); }
        catch (ReturnValue result) { return finite(result.value); }
    }

    public static String canonicalQuery(String name) {
        String result = name.toLowerCase(Locale.ROOT);
        int dot = result.indexOf('.');
        if (dot > 0) result = switch (result.substring(0, dot)) {
            case "q" -> "query" + result.substring(dot);
            case "c" -> "context" + result.substring(dot);
            case "t" -> "temp" + result.substring(dot);
            case "v" -> "variable" + result.substring(dot);
            case "o" -> "option" + result.substring(dot);
            case "l" -> "lunar" + result.substring(dot);
            default -> result;
        };
        if (!VARIABLE.matcher(result).matches())
            throw new UnsupportedOperationException("Unsupported Molang variable namespace: " + name);
        return result;
    }

    private static double finite(double value) {
        if (!Double.isFinite(value)) throw new ArithmeticException("Non-finite Molang result");
        return value;
    }
    private static double bool(boolean value) { return value ? 1 : 0; }
    private static double wrapDegrees(double value) {
        double result = value % 360;
        if (result >= 180) result -= 360;
        if (result < -180) result += 360;
        return result;
    }

    private static final class Parser {
        final String source;
        final boolean functionBody;
        final Set<String> queries = new LinkedHashSet<>(), functions = new LinkedHashSet<>();
        int at;
        Parser(String source, boolean functionBody) { this.source = source; this.functionBody = functionBody; }
        IllegalArgumentException error(String message) {
            return new IllegalArgumentException(message + " at " + at + " in Molang: " + source);
        }
        void space() { while (at < source.length() && Character.isWhitespace(source.charAt(at))) at++; }
        boolean take(String token) {
            space();
            if (!source.startsWith(token, at)) return false;
            at += token.length(); return true;
        }
        boolean takeWord(String word) {
            space();
            if (!source.regionMatches(true, at, word, 0, word.length())) return false;
            int end = at + word.length();
            if (end < source.length() && Character.isJavaIdentifierPart(source.charAt(end))) return false;
            at = end; return true;
        }
        void require(String token) { if (!take(token)) throw error("Expected '" + token + "'"); }

        Node statements(boolean block, int depth) {
            if (depth > 128) throw error("Statement nesting exceeds adapter limit");
            List<Node> statements = new ArrayList<>();
            while (true) {
                space();
                if (at == source.length() || (block && source.charAt(at) == '}')) break;
                boolean returns = takeWord("return");
                Node value = expression(depth + 1);
                statements.add(returns ? q -> { throw new ReturnValue(value.evaluate(q)); } : value);
                if (!take(";")) {
                    space();
                    if (returns || (at != source.length() && !(block && source.charAt(at) == '}')))
                        throw error("Expected ';'");
                    break;
                }
            }
            if (statements.isEmpty()) throw error("Empty Molang expression");
            return q -> {
                double result = 0;
                for (Node statement : statements) result = statement.evaluate(q);
                return result;
            };
        }

        Node expression(int depth) {
            if (depth > 128) throw error("Expression nesting exceeds adapter limit");
            Node value = coalesce(depth + 1);
            if (!take("=")) return value;
            if (!(value instanceof Access access)) throw error("Invalid assignment target");
            if (!access.name().startsWith("temp.") && !access.name().startsWith("variable."))
                throw error("Assignment to external Molang input");
            Node right = expression(depth + 1);
            return q -> {
                double result = finite(right.evaluate(q));
                ((MutableQueries)q).assign(access.name(), result);
                return result;
            };
        }
        Node coalesce(int depth) {
            Node value = conditional(depth + 1);
            while (take("??")) {
                Node left = value, right = conditional(depth + 1);
                value = q -> {
                    Double current = left instanceof Access access ? q.find(access.name()) : Double.valueOf(left.evaluate(q));
                    return current == null ? right.evaluate(q) : current;
                };
            }
            return value;
        }
        Node conditional(int depth) {
            Node condition = binary(0, depth + 1);
            space();
            if (source.startsWith("??", at)) return condition;
            if (!take("?")) return condition;
            Node yes = expression(depth + 1);
            Node no = take(":") ? expression(depth + 1) : q -> 0;
            return q -> condition.evaluate(q) != 0 ? yes.evaluate(q) : no.evaluate(q);
        }

        // Original precedence, including left associative ^ and unary - binding above ^.
        private static final String[][] OPERATORS = {
                {"||"}, {"&&"}, {"==", "!="}, {">=", "<=", ">", "<"}, {"+", "-"}, {"*", "/", "%"}, {"^"}
        };
        Node binary(int level, int depth) {
            if (level == OPERATORS.length) return unary(depth);
            Node left = binary(level + 1, depth);
            while (true) {
                String op = null;
                for (String candidate : OPERATORS[level]) if (take(candidate)) { op = candidate; break; }
                if (op == null) return left;
                Node a = left, b = binary(level + 1, depth);
                left = operation(op, a, b);
            }
        }
        Node unary(int depth) {
            if (depth > 128) throw error("Expression nesting exceeds adapter limit");
            if (take("!")) { Node n = unary(depth + 1); return q -> bool(n.evaluate(q) == 0); }
            if (take("-")) { Node n = unary(depth + 1); return q -> -n.evaluate(q); }
            if (take("(")) { Node n = expression(depth + 1); require(")"); return n; }
            if (take("{")) {
                Node body = statements(true, depth + 1); require("}");
                return q -> { try { return body.evaluate(q); } catch (ReturnValue result) { return result.value; } };
            }
            space();
            Matcher matcher = NUMBER.matcher(source).region(at, source.length());
            if (matcher.lookingAt()) {
                double value = finite(Double.parseDouble(matcher.group()));
                at = matcher.end(); return q -> value;
            }
            int start = at;
            while (at < source.length() && (Character.isLetterOrDigit(source.charAt(at)) || source.charAt(at) == '_'
                    || source.charAt(at) == '.')) at++;
            if (start == at) throw error("Expected number, query, function or group");
            String name = source.substring(start, at).toLowerCase(Locale.ROOT);
            if (take("(")) {
                List<Node> args = new ArrayList<>();
                if (!take(")")) {
                    do { args.add(expression(depth + 1)); } while (take(","));
                    require(")");
                }
                MolangFunctions.Definition definition = MolangFunctions.DEFINITIONS.get(name);
                if (definition != null) {
                    // Original Function.evaluate checks a minimum; the invoker ignores surplus arguments.
                    if (args.size() < definition.arguments().size())
                        throw error(name + " requires at least " + definition.arguments().size() + " arguments");
                    MolangExpression body = helper(name, definition);
                    functions.add(name); functions.addAll(body.functions()); queries.addAll(body.queries());
                    return q -> {
                        Map<String, Double> values = new LinkedHashMap<>();
                        for (int i = 0; i < definition.arguments().size(); i++)
                            values.put(definition.arguments().get(i), finite(args.get(i).evaluate(q)));
                        return body.evaluate(new FunctionScope(q, values));
                    };
                }
                int count = switch (name) {
                    case "math.cos", "math.sin", "math.cosradians", "math.sinradians", "math.abs", "math.asin",
                            "math.atan", "math.floor", "math.ceil", "math.round", "math.trunc", "math.exp", "math.sqrt" -> 1;
                    case "math.pow", "math.mod", "math.min", "math.max", "lunar.get_light_level" -> 2;
                    case "math.clamp", "math.lerp", "math.lerprotate" -> 3;
                    case "math.random", "math.random_integer" -> -1;
                    default -> throw new UnsupportedOperationException("Unsupported Molang function: " + name);
                };
                if (count >= 0 && args.size() != count) throw error(name + " requires " + count + " arguments");
                if (count == -1 && args.size() > 3) throw error(name + " supports at most 3 arguments");
                functions.add(name);
                return q -> {
                    if (name.equals("lunar.get_light_level"))
                        return q.lightLevel(args.get(0).evaluate(q) != 0, args.get(1).evaluate(q) != 0);
                    if (name.equals("math.random") || name.equals("math.random_integer")) {
                        // The embedded integer implementation rounds the unit draw BEFORE range scaling.
                        // Its optional seeded branch uses nextInt(), not a bounded integer distribution.
                        double draw = args.size() == 3
                                ? name.equals("math.random") ? new java.util.Random((long)args.get(2).evaluate(q)).nextDouble()
                                : new java.util.Random((long)args.get(2).evaluate(q)).nextInt()
                                : name.equals("math.random") ? Math.random() : Math.round(Math.random());
                        if (args.size() >= 2) {
                            double a = args.get(0).evaluate(q), b = args.get(1).evaluate(q);
                            return draw * (Math.max(a, b) - Math.min(a, b)) + Math.min(a, b);
                        }
                        return args.isEmpty() ? draw : draw * args.get(0).evaluate(q);
                    }
                    double a = args.get(0).evaluate(q);
                    return switch (name) {
                        case "math.cos" -> Math.cos(a / 180 * Math.PI);
                        case "math.sin" -> Math.sin(a / 180 * Math.PI);
                        case "math.cosradians" -> Math.cos(a);
                        case "math.sinradians" -> Math.sin(a);
                        case "math.clamp" -> Math.min(Math.max(a, args.get(1).evaluate(q)), args.get(2).evaluate(q));
                        case "math.abs" -> Math.abs(a);
                        case "math.asin" -> Math.abs(a) > 1 ? 0 : Math.asin(a);
                        case "math.atan" -> Math.atan(a);
                        case "math.exp" -> Math.exp(a);
                        case "math.sqrt" -> Math.sqrt(a);
                        case "math.floor" -> Math.floor(a);
                        case "math.ceil" -> Math.ceil(a);
                        case "math.round" -> Math.round(a);
                        case "math.trunc" -> a < 0 ? Math.ceil(a) : Math.floor(a);
                        case "math.pow" -> Math.pow(a, args.get(1).evaluate(q));
                        case "math.mod" -> a % args.get(1).evaluate(q);
                        case "math.min" -> Math.min(a, args.get(1).evaluate(q));
                        case "math.max" -> Math.max(a, args.get(1).evaluate(q));
                        case "math.lerp" -> a + (args.get(1).evaluate(q) - a) * args.get(2).evaluate(q);
                        case "math.lerprotate" -> {
                            double from = wrapDegrees(a), to = wrapDegrees(args.get(1).evaluate(q)), diff = from - to;
                            if (diff > 180 || diff < -180) to = from + Math.copySign(360 - Math.abs(diff), diff);
                            yield from + (to - from) * args.get(2).evaluate(q);
                        }
                        default -> throw new AssertionError(name);
                    };
                };
            }
            String query = functionBody && name.matches("(?:a|argument)\\.[a-z_][a-z_0-9]*")
                    ? "argument." + name.substring(name.indexOf('.') + 1) : canonicalQuery(name);
            if (!query.startsWith("argument.")) queries.add(query);
            return new Access(query);
        }

        Node operation(String op, Node a, Node b) {
            return switch (op) {
                case "+" -> q -> a.evaluate(q) + b.evaluate(q);
                case "-" -> q -> a.evaluate(q) - b.evaluate(q);
                case "*" -> q -> a.evaluate(q) * b.evaluate(q);
                // Embedded Operator.apply uses divisor 1 when the divisor is zero.
                case "/" -> q -> { double x = a.evaluate(q), y = b.evaluate(q); return x / (y == 0 ? 1 : y); };
                case "%" -> q -> a.evaluate(q) % b.evaluate(q);
                case "^" -> q -> Math.pow(a.evaluate(q), b.evaluate(q));
                case "==" -> q -> bool(Math.abs(a.evaluate(q) - b.evaluate(q)) < 1e-5);
                case "!=" -> q -> bool(!(Math.abs(a.evaluate(q) - b.evaluate(q)) < 1e-5));
                case "<" -> q -> bool(a.evaluate(q) < b.evaluate(q));
                case "<=" -> q -> bool(a.evaluate(q) <= b.evaluate(q));
                case ">" -> q -> bool(a.evaluate(q) > b.evaluate(q));
                case ">=" -> q -> bool(a.evaluate(q) >= b.evaluate(q));
                case "&&" -> q -> bool(a.evaluate(q) != 0 && b.evaluate(q) != 0);
                case "||" -> q -> bool(a.evaluate(q) != 0 || b.evaluate(q) != 0);
                default -> throw new AssertionError(op);
            };
        }
    }
}
