package StringBuffer;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // constructor 1
        StringBuffer sb = new StringBuffer();

        // constructor 2
        StringBuffer sb2 = new StringBuffer("KunalKushwaha");

        // constructor 3
        StringBuffer sb3 = new StringBuffer(30);

        sb.append("WeMakeDevs");
        sb.append(" is nice! ");

//        sb.insert(2, " Rahul ");

        sb.replace(1, 5, "Kushwaha");
        sb.delete(1, 5);
//        sb.reverse();

        String str = sb.toString();
        System.out.println(str);

        int n = 20;
        String name = RandomString.generate(n);
        System.out.println(name);

        // remove whitespaces

        String sentence = "Hi h hjh  hjkso  siowi    w";
        System.out.println(sentence);
        System.out.println(sentence.replaceAll("\\s", ""));

        // split

        String arr = "Kunal Apoorv Rahul Snehal";
        String[] names = arr.split(" ");
        System.out.println(Arrays.toString(names));

        // round-off
        DecimalFormat df = new DecimalFormat("0.0000");
        System.out.println(df.format(7.29342));
    }
}
