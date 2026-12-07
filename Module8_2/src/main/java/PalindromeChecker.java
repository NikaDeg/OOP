import com.sun.security.auth.NTSid;

public class PalindromeChecker {
    public PalindromeChecker() {
    }

    public boolean isPalindrome(String str) {
        String justLetters = str.replaceAll("[^a-zA-Z]", "");
        String lowerCase = justLetters.toLowerCase();
        String reversed = "";
        for (int i = lowerCase.length() - 1; i >= 0; i--) {
            reversed += lowerCase.charAt(i);
        }
        return lowerCase.equals(reversed);
    }

}
