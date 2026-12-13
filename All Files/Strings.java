import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {
        String a = new String("Swaroop");
        String b = new String("Swaroop");
        System.out.println(a == b);

        // when you only need to check value
        // use .equals method
        System.out.println(a.equals(b));
        System.out.println(a.charAt(0));

        System.out.println(56);
        System.out.println(Arrays.toString(new int[]{2,3,4,5}));
    }
}