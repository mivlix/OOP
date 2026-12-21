package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class InlineTest {
    @Test
    void combinesStringsNumbersAndNestedStyles() {
        Text text = new Text("Оценка ", new Text.Strike("4"), " ", new Text.Bold(5));
        assertEquals("Оценка ~~4~~ **5**", text.toString());
        assertEquals("***оба***", new Text.Bold(new Text.Italic("оба")).toMarkdown());
        assertEquals(" *да* ", new Text.Italic(" да ").toString());
        assertThrows(IllegalArgumentException.class, () -> new Text.Bold("  "));
    }

    @Test
    void escapesLiteralMarkdownButPreservesElements() {
        assertEquals("\\*a\\* \\[b\\] **c**", new Text("*a* [b] ", new Text.Bold("c")).toString());
        assertEquals("\\# title\n1\\. text\n\\- item",
                new Text("# title\n1. text\n- item").toMarkdown());
        assertEquals("1.2", new Text("1.2").toString());
    }

    @Test
    void usesLongerFencesForEmbeddedBackticks() {
        assertEquals("`a*b`", new Text.Code("a*b").toString());
        assertEquals("`` `x` ``", new Text.Code("`x`").toString());
        assertEquals("`  x  `", new Text.Code(" x ").toString());
        assertEquals("`   `", new Text.Code("   ").toString());
        assertThrows(IllegalArgumentException.class, () -> new Text.Code(""));
        assertThrows(IllegalArgumentException.class, () -> new Text.Code("x\ny"));
    }

    @Test
    void formatsLinksAndImagesWithSpecialCharacters() {
        Link link = new Link(new Text.Bold("Java"), "a b(c)");
        assertEquals("[**Java**](a%20b%28c%29)", link.toMarkdown());
        Image image = new Image("[alt]", "pic.png");
        assertEquals("![\\[alt\\]](pic.png)", image.toString());
        assertEquals("[![\\[alt\\]](pic.png)](page)", new Link(image, "page").toString());
        assertThrows(IllegalArgumentException.class, () -> new Link("x", "a\rb"));
    }

    @Test
    void refusesBlocksAndNullInsideText() {
        assertThrows(IllegalArgumentException.class, () -> new Text(new Quote("x")));
        assertThrows(NullPointerException.class, () -> new Text((Object) null));
    }
}
