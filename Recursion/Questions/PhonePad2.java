package Recursion.Questions;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 17: Letter Combinations of a Phone Number
 *
 * Given a string of digits from 2-9, return all possible letter
 * combinations that the number could represent (like old T9 texting).
 */
public class PhonePad2 {

    public static void main(String[] args) {
        System.out.println(letterCombinations("23"));
        System.out.println(letterCombinations(""));
        System.out.println(letterCombinations("7"));
        System.out.println(letterCombinations("23"));
    }
    private static final String[] KEYPAD = {
        "",     // 0
        "",     // 1
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
    };
    static List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();

        if (digits == null || digits.isEmpty()) {
            return result;
        }

        backtrack(result, digits, 0, new StringBuilder());
        return result;
    }

    private static void backtrack(List<String> result, String digits, int index, StringBuilder path) {
        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';
        String letters = KEYPAD[digit];

        for (int i = 0; i < letters.length(); i++) {
            char ch = letters.charAt(i);

            path.append(ch);
            backtrack(result, digits, index + 1, path);

            path.deleteCharAt(path.length() - 1);
        }
    }

    static int padCount(String digits) {
        if (digits == null || digits.isEmpty()) {
            return 0;
        }
        return countHelper(digits, 0);
    }

    private static int countHelper(String digits, int index) {
        if (index == digits.length()) {
            return 1;
        }
        int digit = digits.charAt(index) - '0';
        String letters = KEYPAD[digit];
        int count = 0;
        for (int i = 0; i < letters.length(); i++) {
            count += countHelper(digits, index + 1);
        }
        return count;
    }
}
