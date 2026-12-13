import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

//        System.out.print("Enter a valid fruit :");
//        String fruit = in.next();


//        switch (fruit) {
//            case "Mango" -> System.out.println("King of fruits");
//            case "Apple" -> System.out.println("A sweet red fruit");
//            case "Orange" -> System.out.println("Round fruit");
//            case "Grapes" -> System.out.println("Small fruit");
//            default -> System.out.print("Please enter a valid fruit :");
//        }

//        int day = in.nextInt();
//        switch (day) {
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("Wednesday");
//            case 4 -> System.out.println("Thursday");
//            case 5 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");
//        }
//        System.out.print("Enter a EmpNo :");
        int empno = in.nextInt();
        String dept = in.next();

        switch (empno) {
            case 1 -> System.out.println("Kunal Kushwaha");
            case 2 -> System.out.println("Rahul Rana");
            case 3 -> {
                System.out.println("Emp Number 3");
                switch (dept) {
                    case "IT" -> System.out.println("IT department");
                    case "Management" -> System.out.println("Management");
                    default -> System.out.println("No department entered");
                }
            }
            default -> System.out.println("Enter correct EmpNo");
        }
    }
}