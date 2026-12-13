package OOP.access;

public class Main {
    public static void main(String[] args) {
        A obj = new A(10, "Swaroop");
        // 1.access the data members
        // 2.modify the data members

        obj.getNum();
        int n = obj.num;
    }
}
