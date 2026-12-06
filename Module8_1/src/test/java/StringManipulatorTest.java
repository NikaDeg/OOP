import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {
    @Test
    void canConcatenate(){
        StringManipulator s = new StringManipulator();
        String concatenated = s.concatenate("Hello ","world");
        assertEquals("Hello world", concatenated);
    }
    @Test
    void canFindLength(){
        StringManipulator s = new StringManipulator();
        int length = s.findLength("Hello my dear");
        assertEquals(13, length);
    }
    @Test
    void canToUpper(){
        StringManipulator s = new StringManipulator();
        String upper = s.convertToUpperCase("Hello");
        assertEquals("HELLO", upper);
    }
    @Test
    void canToLower(){
        StringManipulator s = new StringManipulator();
        String lower = s.convertToLowerCase("HeLLo");
        assertEquals("hello", lower);
    }
    @Test
    void canFindSubString() {
        StringManipulator s = new StringManipulator();
        assertTrue(s.containsSubstring("Hello world", "world"));
        assertFalse(s.containsSubstring("Hello world", "bye"));
    }


}
