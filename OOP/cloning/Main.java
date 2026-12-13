package OOP.cloning;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException{
        Human swaroop = new Human(20, "Swaroop Mane");
//        Human twin = new Human(swaroop);

        Human twin = (Human)swaroop.clone();
        System.out.println(twin.age + " " + twin.name);
        System.out.println(Arrays.toString(twin.arr));

        twin.arr[0] = 100;

        System.out.println(Arrays.toString(swaroop.arr));
    }
}
