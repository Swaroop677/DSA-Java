package LargeNumbers;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        BD();
    }

    static void BD() {
        double x = 0.03;
        double y = 0.04;
//        double ans = y - x;
//        System.out.println(ans);

        BigDecimal X = new BigDecimal("0.03");
        BigDecimal Y = new BigDecimal("0.04");
        BigDecimal ans = Y.subtract(X);
//        System.out.println(ans);

        BigDecimal a = new BigDecimal("3423423423.23423423");
        BigDecimal b = new BigDecimal("457567789789.6867867");

        // operations
        System.out.println(b.add(a));
        System.out.println(b.subtract(a));
        System.out.println(b.multiply(a));

        // constants
        BigDecimal con = BigDecimal.ONE;
    }

        static void BI() {
            int a = 30;
            int b = 67;

            BigInteger A = BigInteger.valueOf(33);
            BigInteger B = BigInteger.valueOf(3345332);
            int c = B.intValue(); // convert BI to int
            BigInteger C = new BigInteger("32398792759836454");
            BigInteger X = new BigInteger("9869029687436");

            // constants
            BigInteger D = BigInteger.ONE;

            // addition
            BigInteger s = A.add(B);

            BigInteger m = C.multiply(X);
            BigInteger sub = C.subtract(X);
            BigInteger d  = X.divide(C);
            BigInteger rem = C.remainder(X);

            if (X.compareTo(C) < 0) {
            System.out.println("Yes");
        }
        System.out.println(Factorial.fact(23));
//
//        System.out.println(s);
//        System.out.println(C);
//        System.out.println(m);
        }
}
