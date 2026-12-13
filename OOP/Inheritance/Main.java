package OOP.Inheritance;

public class Main {
    public static void main(String[] args) {
        Box box1 = new Box(4.6, 7.9, 9.9);
        Box box2 = new Box(box1);
//        System.out.println(box1.l + " " + box1.w + " " + box1.h);

//        BoxWeight box3 = new BoxWeight();
//        BoxWeight box4 = new BoxWeight(2, 3, 4, 8);
//        System.out.println(box3.h + " " + box3.weight);
//        System.out.println(box4.l + " " + box4.h + " " + box4.w + " " + box4.weight);

//        Box box5 = new BoxWeight(1, 3, 4, 8);
//        System.out.println(box5);
        // Note : It is actually the type of the reference variable and not the type of the object that actually determines what members can be accessed

//        BoxPrice box = new BoxPrice(5, 8, 200);
//        System.out.println(box.cost + " "+ box.weight + " " + box.side);

//        Box.greeting();

        Box box = new BoxWeight();
        box.greeting();
        // static methods can be inherited but not overriden
    }
}
