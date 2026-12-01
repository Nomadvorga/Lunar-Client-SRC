package lunardeobf;

import java.util.Set;
import java.util.regex.Pattern;

/** Identifier rules: what counts as an obfuscated name and what is a legal Java identifier. */
final class Names {
    static final String DEFAULT_OBF_PATTERN = "[CIOHR]{8,}";

    private static final Set<String> KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void",
            "volatile", "while", "true", "false", "null", "var", "record", "yield", "sealed", "permits",
            "_");

    private final Pattern obf;

    Names(String obfPattern) {
        this.obf = Pattern.compile(obfPattern);
    }

    boolean isObf(String identifier) {
        return obf.matcher(identifier).matches();
    }

    static boolean isIdentifier(String s) {
        if (s == null || s.isEmpty() || KEYWORDS.contains(s)) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(s.charAt(0))) {
            return false;
        }
        for (int i = 1; i < s.length(); i++) {
            if (!Character.isJavaIdentifierPart(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    static String packageOf(String internalName) {
        int i = internalName.lastIndexOf('/');
        return i < 0 ? "" : internalName.substring(0, i);
    }

    static String simpleOf(String internalName) {
        return internalName.substring(internalName.lastIndexOf('/') + 1);
    }

    /** Parameter part of a method descriptor, including the parentheses. */
    static String params(String desc) {
        return desc.substring(0, desc.indexOf(')') + 1);
    }
}
