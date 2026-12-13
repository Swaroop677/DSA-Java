package Recursion;

public class Steps {
    public static void main(String[] args) {

    }
    public int numberOfSteps(int num){
        return helper(num, 0);
    }

    private int helper(int num, int steps){
        if (num == 0){
            return steps;
        }
        if (num % 2 == 0){
            return helper(num/2, steps+1);
        }
        return helper(num-1, steps+1);
    }

    // We are using an helper function because we need to put these values in recursion calls.
    // and we can only pass the recursion calls when we put these values in the arguments.
}
