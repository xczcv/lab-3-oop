package lab3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Lab3TextProcessorTest {

    @Test
    void variant4216_constants() {
        int record = 4216;
        assertEquals(1, Math.floorMod(record, 3));
        assertEquals(0, Math.floorMod(record, 17));
    }

    @Test
    void findsMaxSentenceCountWithSameWord_simpleCase() {
        StringBuffer text = new StringBuffer("Cat runs. Dog runs! Cat sleeps.");
        Lab3TextProcessor.Result r = Lab3TextProcessor.findMaxSentenceCountWithSameWords(text);
        assertEquals(3, r.getSentenceCount());
        assertEquals(2, r.getMaxCount());
        assertTrue(r.getWords().contains("cat"));
        assertTrue(r.getWords().contains("runs"));
    }

    @Test
    void countsWordOncePerSentence_evenIfRepeated() {
        StringBuffer text = new StringBuffer("Cat cat cat. Cat.");
        Lab3TextProcessor.Result r = Lab3TextProcessor.findMaxSentenceCountWithSameWords(text);
        assertEquals(2, r.getMaxCount());
        assertTrue(r.getWords().contains("cat"));
    }

    @Test
    void emptyText_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> Lab3TextProcessor.findMaxSentenceCountWithSameWords(new StringBuffer("   ")));
    }

    @Test
    void nullText_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> Lab3TextProcessor.findMaxSentenceCountWithSameWords(null));
    }
}
