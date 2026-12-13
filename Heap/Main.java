package Heap;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
//        // Here, we replace 'T' with 'Integer'
//        Heap<Integer> myHeap = new Heap<>();
//
//        try {
//            myHeap.insert(25);
//            myHeap.insert(10);
//            myHeap.insert(35);
//            myHeap.insert(5);
//
//            // Since it's a Min-Heap, '5' should come out first
//            System.out.println("Removed: " + myHeap.remove()); // Output: 5
//            System.out.println("Removed: " + myHeap.remove()); // Output: 10
//
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }

//        myHeap.insert(34);
//        myHeap.insert(45);
//        myHeap.insert(22);
//        myHeap.insert(89);
//        myHeap.insert(76);
//
//        ArrayList list = myHeap.heapSort();
//        System.out.println(list);

        String str = "abbccda";
        HuffmanCoder hf = new HuffmanCoder(str);
        String cs = hf.encode(str);
        System.out.println(cs);
        String ds = hf.decode(cs);
        System.out.println(ds);

        // Bitset can be used; like a array but a bit at each index
    }
}












