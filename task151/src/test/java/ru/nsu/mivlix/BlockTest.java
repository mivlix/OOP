package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BlockTest {
    @Test
    void acceptsOnlySixHeadingLevels() {
        assertEquals("# A", new Heading(1, "A").toMarkdown());
        assertEquals("###### **B**", new Heading(6, new Text.Bold("B")).toString());
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "A"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "B"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(1, "A\nB"));
    }

    @Test
    void quotesEveryLineAndSupportsNesting() {
        assertEquals("> A\n> \n> B", new Quote("A\r\n\r\nB").toString());
        assertEquals("> > **A**", new Quote(new Quote(new Text.Bold("A"))).toString());
    }

    @Test
    void indentsNestedListsAndContinuationLines() {
        MarkdownList child = new MarkdownList.Builder().addItem("a\nb").addItem(2).build();
        MarkdownList list = new MarkdownList.Builder().ordered()
                .addItem("Тема", child).addItem(new Text.Italic("Итог")).build();
        assertEquals("1. Тема\n   - a\n     b\n   - 2\n2. *Итог*", list.toString());
        assertThrows(IllegalStateException.class, () -> new MarkdownList.Builder().build());
    }

    @Test
    void alignsContinuationsAfterTwoDigitListNumbers() {
        MarkdownList.Builder list = new MarkdownList.Builder().ordered();
        for (int i = 1; i <= 10; i++) {
            list.addItem("a\nb");
        }
        assertEquals("    b", list.build().toString().lines().toList().getLast());
    }

    @Test
    void codeBlocksKeepIndentationAndDoNotCloseEarly() {
        assertEquals("```\n```", new CodeBlock("").toString());
        assertEquals("```java\n    run();\n```", new CodeBlock("java", "    run();").toString());
        assertEquals("````md\n```\n````", new CodeBlock("md", "```\n").toString());
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock("a\nb", "x"));
    }

    @Test
    void documentSeparatesBlocksAndSnapshotsTasks() {
        Document.Builder builder = new Document.Builder().add(new Heading(2, "План"))
                .add(new Task(true, "Код"));
        Document first = builder.build();
        builder.add(new Task(false, new Text.Bold("Тесты")));
        assertEquals("## План\n\n- [x] Код", first.toString());
        assertEquals("## План\n\n- [x] Код\n\n- [ ] **Тесты**", builder.build().toString());
    }
}
