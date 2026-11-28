package other;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class Palindrome {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
        
        int size = str.length();
        int left = 0;
        int rigth = size - 1;

        while (left <= rigth) {
            char charLeft = str.charAt(left);
            char charRigth = str.charAt(rigth);

            if (charLeft == charRigth) {
                left ++;
                rigth --;
                continue;
            } return false;
        } return true;
}

@DisplayName ("Проверка строки на палиндром")
@ParameterizedTest 
@ValueSource (strings = {"A man, a plan, a canal: Panama", "race a car", " "})
public void testIsPalindrome(String s){
    if (s.equals("A man, a plan, a canal: Panama")) {
        assertTrue(isPalindrome(s));
    } else if (s.equals("race a car")) {
        assertFalse(isPalindrome(s));
    } else if (s.equals(" ")) {
        assertTrue(isPalindrome(s));
    } else {
        throw new IllegalArgumentException("Input is unknown: " + s);
    }
}   
    
}
