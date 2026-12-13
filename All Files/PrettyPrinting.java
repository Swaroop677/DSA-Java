import java.util.ArrayList;

public class PrettyPrinting {
    public static void main(String[] args) {
        float a = 453.1284f;
        System.out.printf("Formatted number is %.2f \n", a);
        System.out.printf("Pie :%.3f\n", Math.PI);
        System.out.printf("Hello my name is %s and I am %s", "Swaroop", "Cool");

        System.out.println('a' + 'b');
        System.out.println("a" + "b");
        System.out.println((char) ('a' + 3));

        System.out.println("a" + 1);
        // this is same as after a few steps: "a" + "1"
        // integer will be converted to Integer that will call toString()

        System.out.println("Kunal" + new ArrayList<>());
        System.out.println("Swaroop" + new Integer(56));

        // The operator "+" is only defined for Primitives and when one of these values is a String.
        System.out.println(new Integer(56) + "" + new ArrayList<>());
        String ans = new Integer(56) + "" + new ArrayList<>();
        System.out.println(ans);

        System.out.println("a" + 'b');
    }
}
