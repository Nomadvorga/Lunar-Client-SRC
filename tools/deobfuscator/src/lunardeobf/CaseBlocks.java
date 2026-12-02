package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;

/**
 * The statements of a {@code case} as a block, for the refiners that go through the statements of
 * blocks: a {@code case} holds its statements without one. The braces are marked with comments
 * and taken out again once a refiner has worked on the text, so the source never keeps them: a
 * block would end the scope of the locals declared in it.
 */
final class CaseBlocks {
    private static final String OPEN = "/*case:*/{";
    private static final String CLOSE = "}/*:case*/";

    final String text;
    /** The ranges the text was marked for, moved to where they are in the marked text. */
    final SourceForms.Touching ranges = new SourceForms.Touching();
    private final int cases;

    private CaseBlocks(String text, int cases) {
        this.text = text;
        this.cases = cases;
    }

    /** The text with a marked block around the statements of each {@code case} that touches the ranges; null when there is none. */
    static CaseBlocks mark(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges == null || ranges.isEmpty() || !text.contains("case ") && !text.contains("default:")
                ? null : SourceForms.parse(text);
        if (parsed == null || text.contains(OPEN) || text.contains(CLOSE)) {
            return null;
        }
        List<Integer> opened = new ArrayList<>();
        List<Integer> closed = new ArrayList<>();
        new TreeScanner<Void, Void>() {
            @Override public Void visitCase(CaseTree node, Void unused) {
                List<? extends StatementTree> statements = node.getStatements();
                if (statements != null && !statements.isEmpty() && !(statements.size() == 1 && statements.get(0) instanceof BlockTree)) {
                    int start = parsed.start(statements.get(0));
                    int end = parsed.end(statements.get(statements.size() - 1));
                    for (int[] range : ranges) {
                        if (start >= 0 && end > start && start <= range[1] && end >= range[0]) {
                            opened.add(start);
                            closed.add(end);
                            break;
                        }
                    }
                }
                return super.visitCase(node, unused);
            }
        }.scan(parsed.unit, null);
        if (opened.isEmpty()) {
            return null;
        }
        StringBuilder out = new StringBuilder();
        // The length of what is put in before each offset of the text.
        int[] before = new int[text.length() + 2];
        int added = 0;
        for (int at = 0; at <= text.length(); at++) {
            if (closed.contains(at)) {
                out.append(CLOSE);
                added += CLOSE.length();
            }
            before[at] = added;
            if (opened.contains(at)) {
                out.append(OPEN);
                added += OPEN.length();
            }
            if (at < text.length()) {
                out.append(text.charAt(at));
            }
        }
        before[text.length() + 1] = added;
        CaseBlocks marked = new CaseBlocks(out.toString(), opened.size());
        for (int[] range : ranges) {
            marked.ranges.add(new int[] {range[0] + before[Math.min(range[0], text.length())],
                    range[1] + before[Math.min(range[1] + 1, text.length() + 1)]});
        }
        return marked;
    }

    /** A refiner's result for {@link #text} without the marked braces; null when the refiner took some of them away. */
    String unmarked(String refined) {
        if (refined == null || count(refined, OPEN) != cases || count(refined, CLOSE) != cases) {
            return null;
        }
        return refined.replace(OPEN, "").replace(CLOSE, "");
    }

    private static int count(String text, String part) {
        int count = 0;
        for (int at = text.indexOf(part); at >= 0; at = text.indexOf(part, at + part.length())) {
            count++;
        }
        return count;
    }
}
