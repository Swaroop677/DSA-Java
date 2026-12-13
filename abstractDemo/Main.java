package abstractDemo;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(30);
        son.career();

        Daughter daughter = new Daughter(24);
        daughter.career();

        Parent.hello();
    }
}
