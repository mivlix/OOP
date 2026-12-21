package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TableTest {
    @Test
    void rendersAssignmentExampleExactly() {
        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");
        int[] values = {8, 2, 3, 6, 3};
        for (int i = 0; i < values.length; i++) {
            int value = values[i];
            tableBuilder.addRow(i + 1, value > 5 ? new Text.Bold(String.valueOf(value)) : value);
        }
        String expected = """
                | Index | Random |
                | -----:| ------ |
                | 1 | **8** |
                | 2 | 2 |
                | 3 | 3 |
                | 4 | **6** |
                | 5 | 3 |""";
        assertEquals(expected, tableBuilder.build().toString());
    }

    @Test
    void supportsCenterAndShortHeaders() {
        Table table = new Table.Builder().addRow("x", "y")
                .withAlignments(Table.ALIGN_CENTER, Table.ALIGN_RIGHT).build();
        assertEquals("| x | y |\n|:---:| ---:|", table.toMarkdown());
    }

    @Test
    void protectsPipesAndLineBreaksInsideCells() {
        Table table = new Table.Builder().addRow("A", "B")
                .addRow("a|b\r\nc", new Text.Code("x | y")).build();
        assertEquals("| A | B |\n| --- | --- |\n| a\\|b<br>c | `x \\| y` |", table.toString());
    }

    @Test
    void laterChangesDoNotAffectBuiltTable() {
        Table.Alignment[] options = {Table.ALIGN_RIGHT};
        Object[] headers = {"ID"};
        Table.Builder builder = new Table.Builder().withAlignments(options).addRow(headers);
        options[0] = Table.ALIGN_LEFT;
        headers[0] = "Changed";
        Table first = builder.build();
        builder.withAlignments().addRow(1);
        assertEquals("| ID |\n| ---:|", first.toString());
        assertEquals("| ID |\n| --- |\n| 1 |", builder.build().toString());
    }

    @Test
    void rejectsWrongWidthWithoutDamagingBuilder() {
        Table.Builder builder = new Table.Builder();
        assertThrows(IllegalStateException.class, builder::build);
        assertThrows(IllegalArgumentException.class, builder::addRow);
        builder.withAlignments(Table.ALIGN_CENTER);
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1, 2));
        builder.addRow("Score");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow("a", "b"));
        assertThrows(IllegalArgumentException.class,
                () -> builder.withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT));
        assertEquals("| Score |\n|:-----:|", builder.build().toString());
    }

    @Test
    void countsHeaderTowardsRowLimit() {
        Table.Builder builder = new Table.Builder();
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(0));
        builder.withRowLimit(2).addRow("A").addRow(42);
        assertThrows(IllegalStateException.class, () -> builder.addRow(43));
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(1));
        assertEquals("| A |\n| --- |\n| 42 |", builder.build().toMarkdown());
    }
}
