package OOP.intro;

public class WrapperExample {
    public static void main(String[] args) {

        Integer a = 10;
        Integer b = 20;
        swap(a, b);
        System.out.println(a + " " + b);
        final A kunal = new A("Kunal Kushwaha");
        kunal.name = "other name";

        // when a non primitive is final, you cannot reassign it.
//        kunal = new A("new object");

        A obj;
        for (int i = 0; i < 1000000; i++) {
            obj = new A("Random name");
        }
    }

    static void swap(Integer a, Integer b) {
        Integer temp = a;
        a = b;
        b = temp;
    }
}
class A {
    final int num = 10;
    String name;

     public A(String name) {
//         System.out.println("Object created");
         this.name = name;
     }

     @Override
     protected void finalize() throws Throwable {
         System.out.println("Object is destroyed");
     }
 }