package com.aryandevccodes.rag_chatbot_demo2.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class TextChunkerTest {

    private final TextChunker chunker = new TextChunker();

    @Test
    void createsOverlappingChunksWithoutLosingCharacters() {
        List<String> chunks = chunker.chunk("abcdef", 4, 2);

        assertEquals(List.of("abcd", "cdef"), chunks);
    }

    @Test
    void trimsInputBeforeChunking() {
        assertEquals(List.of("abc", "def"), chunker.chunk("  abcdef  ", 3, 0));
    }

    @Test
    void returnsNoChunksForNullOrBlankInput() {
        assertTrue(chunker.chunk(null, 10, 2).isEmpty());
        assertTrue(chunker.chunk("   ", 10, 2).isEmpty());
    }

    @Test
    void rejectsNonPositiveChunkSize() {
        assertThrows(IllegalArgumentException.class, () -> chunker.chunk("text", 0, 0));
        assertThrows(IllegalArgumentException.class, () -> chunker.chunk("text", -1, 0));
    }

    @Test
    void rejectsNegativeOrTooLargeOverlap() {
        assertThrows(IllegalArgumentException.class, () -> chunker.chunk("text", 4, -1));
        assertThrows(IllegalArgumentException.class, () -> chunker.chunk("text", 4, 4));
    }

    @Test
    void returnedChunksAreImmutable() {
        List<String> chunks = chunker.chunk("abcdef", 4, 2);

        assertThrows(UnsupportedOperationException.class, () -> chunks.add("extra"));
    }
}
