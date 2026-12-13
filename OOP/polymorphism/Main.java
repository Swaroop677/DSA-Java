package OOP.polymorphism;

public class Main {
    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Shapes circle = new Circle(); // what it is able to access is defined by the type of the reference(left) and which one it is able to access is defined by the object(right).
        Square square = new Square();

        shape.area();
        circle.area();
        square.area();
    }
}
