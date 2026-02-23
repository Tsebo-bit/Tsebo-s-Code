import java.io.*;
import java.text.DecimalFormat;
import java.util.*;

class Node {
    int key;
    String data;

    Node(int k, String d) {
        key = k;
        data = d;
    }
}

public class practical13 {

    public static int N = 32654;   // Maximum possible keys

    public static void main(String[] args) throws Exception {

        DecimalFormat fourD = new DecimalFormat("0.0000");
        DecimalFormat fiveD = new DecimalFormat("0.00000");

        ArrayList<Node> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("ulysses.numbered"));
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ", 2);
            int key = Integer.parseInt(parts[0]);
            String data = parts[1];
            list.add(new Node(key, data));
        }
        br.close();

        Node[] array = list.toArray(new Node[0]);
        Arrays.sort(array, Comparator.comparingInt(n -> n.key));
        int repetitions = 30;
        Random random = new Random();

        double linearTotal = 0;
        double linearTotalSq = 0;

        double binaryTotal = 0;
        double binaryTotalSq = 0;

        for (int i = 0; i < repetitions; i++) {

            int randomKey = random.nextInt(32654) + 1;

            // ----- Linear Search Timing -----
            long start = System.nanoTime();
            linearSearch(array, randomKey);
            long finish = System.nanoTime();

            double time = (finish - start) / 1_000_000.0;
            linearTotal += time;
            linearTotalSq += time * time;

            // ----- Binary Search Timing -----
            start = System.nanoTime();
            binarySearch(array, randomKey);
            finish = System.nanoTime();

            time = (finish - start) / 1_000_000.0;
            binaryTotal += time;
            binaryTotalSq += time * time;
        }

        double linearAve = linearTotal / repetitions;
        double linearStd =
                Math.sqrt(linearTotalSq - repetitions * linearAve * linearAve)
                        / (repetitions - 1);

        double binaryAve = binaryTotal / repetitions;
        double binaryStd =
                Math.sqrt(binaryTotalSq - repetitions * binaryAve * binaryAve)
                        / (repetitions - 1);

        System.out.println("\nRESULTS");
        System.out.println("--------------------------------");
        System.out.println("Linear Average (ms):  " + fiveD.format(linearAve));
        System.out.println("Linear Std Dev (ms):  " + fourD.format(linearStd));
        System.out.println("Binary Average (ms):  " + fiveD.format(binaryAve));
        System.out.println("Binary Std Dev (ms):  " + fourD.format(binaryStd));
        System.out.println("--------------------------------");
    }

    static Node linearSearch(Node[] arr, int key) {
        for (Node n : arr) {
            if (n.key == key)
                return n;
        }
        return null;
    }

    static Node binarySearch(Node[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid].key == key)
                return arr[mid];
            else if (arr[mid].key < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return null;
    }
}