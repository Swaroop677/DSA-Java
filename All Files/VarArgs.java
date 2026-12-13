import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(67);
        fun("Swaroop Mane");
        int ans = sum(3,4,5);
        System.out.println(ans);
        demo(1,2,3,4);
        demo("Swaroop","Mane");
    }

    static void demo(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v) {
        System.out.println(Arrays.toString(v));
    }

    static int sum(int a, int b) {
        System.out.println("Sum1");
        return a + b;
    }

    static int sum(int a, int b, int c) {
        System.out.println("Sum2");
        return a + b + c;
    }
    static void fun(int a) {
        System.out.println(a);
    }
    static void fun(String name) {
        System.out.println(name);
    }
}
