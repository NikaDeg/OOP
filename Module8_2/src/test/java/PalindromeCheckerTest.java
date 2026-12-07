import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {
    @Test
    void ifPalindrome(){
        PalindromeChecker p = new PalindromeChecker();
        assertFalse(p.isPalindrome("Hello"));
        assertTrue(p.isPalindrome("ABBA"));
        assertTrue(p.isPalindrome("My day yad ym"));
        assertTrue(p.isPalindrome("With, some, commas, sammoc, emos, htiw"));
    }
}
