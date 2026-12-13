import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // Syntax
        ArrayList<Integer> list = new ArrayList<>(10);

//        list.add(67);
//        list.add(234);
//        list.add(456);
//        list.add(867);
//        list.add(120);
//        list.add(245);


//        list.remove(2);
//        list.set(0,99);
//        System.out.println(list.contains(234));
//        System.out.println(list);

        // input
        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }
        for (int i = 0; i < 5; i++) {
            System.out.print(list.get(i) + " "); // pass index here, list[index] syntax will not work here.
        }

        System.out.println(list);
    }
}