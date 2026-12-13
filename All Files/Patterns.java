public class Patterns {
    public static void main(String[] args) {
//        pattern1(4);
//        pattern2(4);
//        pattern3(5);
//        pattern4(5);
//        pattern5(5);
//        pattern17(4);
        pattern18(5);
//        pattern28(5);
//        pattern30(5);
//        pattern31(4);
    }

    static void pattern1(int n) {
        for (int row = 1; row <= n; row++) {
            // for every row, run the col
            for (int col = 1; col <= n; col++) {
                System.out.print("* ");
            }
            // when one row is printed, we need to add a newline
            System.out.println();
        }
        System.out.println();
    }

    
    static void pattern2(int n) {
        for (int row = 1; row <= n; row++) {
            // for every row, run the col
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            // when one row is printed, we need to add a newline
            System.out.println();
        }
        System.out.println();
    }


    static void pattern3(int n) {
        for (int row = 0; row <= n; row++) {
            // for every row, run the col
            for (int col = 1; col <= n - row; col++) {
                System.out.print("* ");
            }
            // when one row is printed, we need to add a newline
            System.out.println();
        }
    }


    static void pattern4(int n) {
       for (int row = 1; row <= n; row++) {
            // for every row, run the col
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            // when one row is printed, we need to add a newline
            System.out.println();
        }
        System.out.println();
    }


    static void pattern5(int n) {
        for (int row = 1; row <= 2 * n; row++) {
//            if (row >= n) {
//                totalColsInRows = 2 * n - row - 1;
//            } else {
//                totalColsInRows = row;
//            }
            int totalColsInRows = row > n ? 2 * n - row: row;
            for (int col = 0; col < totalColsInRows; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    static void pattern17(int n) {
        for (int row = 1; row <= 2 * n; row++) {

            int c = row > n ? 2 * n - row: row;

            for (int space = 0; space < n - c; space++) {
                System.out.print("  ");
            }

            for (int col = c; col >= 1; col--) {
                System.out.print(col + " ");
            }
            for (int col = 2; col <= c; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }


    static void pattern18(int n) {

        // Upper part of diamond
        for (int i = 0; i < n; i++) {
            for (int j = n - i; j > 1; j--) {
                System.out.print("*");
            }
            for (int j = 0; j < i * 2; j++) {
                System.out.print(" ");
            }
            for (int j = n - i; j > 1; j--) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower part of diamond
        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - i; j > 1; j--) {
                System.out.print("*");
            }
            for (int j = 0; j < i * 2; j++) {
                System.out.print(" ");
            }
            for (int j = n - i; j > 1; j--) {
                System.out.print("*");
            }
            System.out.println();
//        for (int row = 1; row <= 2 * n; row++) {
//        int totalColsInRows = row > n ? 2 * n - row: row;
//
//        // Print stars for the first half of the row
//        for (int col = 0; col < totalColsInRows; col++) {
//            System.out.print("*");
//        }
//
//        // Print spaces in the middle
//        int noOfSpaces = n - totalColsInRows;
//        for (int s = 0; s < noOfSpaces; s++) {
//            System.out.print(" ");
//        }
//
//        // Print stars for the second half of the row
//        for (int col = 0; col < totalColsInRows; col++) {
//            System.out.print("*");
//        }
//        System.out.println();
    }


//       for (int row = 1; row <= 2 * n; row++) {
//           int totalColsInRows = row > n ? 2 * n - row: row;
//           for (int col = 0; col < totalColsInRows; col++) {
//               System.out.print("* ");
//           }
//
//           int noOfSpaces = 2 * (n - totalColsInRows);
//           for (int spaces = 0; spaces < noOfSpaces; spaces++) {
//               System.out.print(" ");
//           }
//
//           for (int col = 0; col < totalColsInRows; col++) {
//               System.out.println("* ");
//           }
//           System.out.println();
//       }
    }


    static void pattern28(int n) {
        for (int row = 1; row <= 2 * n; row++) {
            int totalColsInRows = row > n ? 2 * n - row: row;

            int noOfSpaces = n - totalColsInRows;
            for (int s = 0; s < noOfSpaces; s++) {
                System.out.print(" ");
            }
            for (int col = 0; col < totalColsInRows; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    static void pattern30(int n) {
        for (int row = 0; row <= n; row++) {

            for (int space = 0; space < n - row; space++) {
                System.out.print("  ");
            }

            for (int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }
            for (int col = 2; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
        System.out.println();
    }


    static void pattern31(int n) {
        int originalN = n;
        n = 2 * n - 1;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                int atEveryIndex = originalN - Math.min(Math.min(row, col), Math.min(n - row - 1, n - col - 1));
                System.out.print(atEveryIndex + " ");
            }
            System.out.println();
        }
    }
}