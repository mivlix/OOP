package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class ElementTest {
    private List<Element> examples() {
        return List.of(new Text("A"), new Text.Bold("A"), new Text.Italic("A"),
                new Text.Strike("A"), new Text.Code("A"), new Link("A", "url"),
                new Image("A", "url"), new Quote("A"), new Heading(2, "A"),
                new Task(true, "A"), new CodeBlock("A"),
                new MarkdownList.Builder().addItem("A").build(),
                new Table.Builder().addRow("A").addRow(1).build(),
                new Document.Builder().add(new Text("A")).build());
    }

    @Test
    void allTypesHaveValueEqualityAndConsistentHashes() {
        List<Element> first = examples();
        List<Element> second = examples();
        assertEquals(first, second);
        assertEquals(new HashSet<>(first), new HashSet<>(second));
        assertEquals(first.size(), new HashSet<>(first).size());
        for (Element element : first) {
            assertTrue(element.equals(element));
            assertFalse(element.equals(null));
            assertFalse(element.equals(element.toString()));
            assertEquals(element.toString(), element.toMarkdown());
        }
    }

    @Test
    void distinguishesContentTypeAndTaskState() {
        assertFalse(new Text("A").equals(new Text("B")));
        assertFalse(new Task(false, "A").equals(new Task(true, "A")));
        assertFalse(new Text("A").equals(new Document.Builder().add(new Text("A")).build()));
    }
}
