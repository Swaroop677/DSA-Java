package Recursion.Concepts;

import java.util.ArrayList;

// Video 33 - Recursion Permutations
public class Permutations {
    public static void main(String[] args) {
        permutations("", "abc");

        ArrayList<String> ans = permutationsList("", "abc");
        System.out.println(ans);

        System.out.println(permutationsCount("", "abc"));
    }

    static void permutations(String p, String up) {
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i); // first
            String s = p.substring(i, p.length()); // second
            permutations(f + ch + s, up.substring(1)); // Recursive function
        }
    }

    // Returning output as an ArrayList:-
    static ArrayList<String> permutationsList(String p, String up) {
        if (up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        // local to this call
        ArrayList<String> ans = new ArrayList<>();

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i); // first
            String s = p.substring(i, p.length()); // second
            // addAll will add all answers from the recursion call in the list
            ans.addAll(permutationsList(f + ch + s, up.substring(1))); // Recursive function
        }
        return ans;
    }

    // Returning the number of permutations (count):-
    static int permutationsCount(String p, String up) {
        if (up.isEmpty()){
            return 1;
        }
        int count = 0;
        char ch = up.charAt(0);

        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i, p.length());
            count = count + permutationsCount(f + ch + s, up.substring(1));
        }
        return count;
    }
}
 