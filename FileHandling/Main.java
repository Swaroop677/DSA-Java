package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) {
        // InputStream Reader
//        try(InputStreamReader isr = new InputStreamReader(System.in)) {
//            System.out.print("Enter some letters :");
//            int letters = isr.read();
//            while(isr.ready()) {
//                System.out.println((char) letters);
//                letters = isr.read();
//            }
////            isr.close();
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }

//         File Reader
//        try(FileReader fr = new FileReader("FileHandling/note.txt")) {
//            int letters = fr.read();
//            while(fr.ready()) {
//                System.out.print((char) letters);
//                letters = fr.read();
//            }
////            fr.close();
//            System.out.println();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }


//        // byte to char stream and then reading char stream
//        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
//            System.out.println("You typed: " + br.readLine());
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
//
//        try(BufferedReader br = new BufferedReader(new FileReader("FileHandling/note.txt"))) {
//            while (br.ready()) {
//                br.readLine();
//            }
//            System.out.println("You typed: " + br.readLine());
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }

        // output
//        OutputStream os = System.out;
//        os.write(😂); // range is exceeded
//        System.out.println();
//
//        try(OutputStreamWriter osw = new OutputStreamWriter(System.out)) {
//            osw.write("Hello World");
//            osw.write(97);
//            osw.write(10);
//            osw.write('A');
//            osw.write('\n');
//            char[] arr = "hello world".toCharArray();
//            osw.write(arr);
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }


        // FileWriter
        try(FileWriter fw = new FileWriter("FileHandling/note.txt")) {
            fw.write("Hello World, my name is Rahul");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // BufferedWriter
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("FileHandling/note.txt"))) {
            bw.write("Jai Shree Ram");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
