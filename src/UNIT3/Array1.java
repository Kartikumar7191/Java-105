import java.util.*;

public class Array1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();    // read the size
        int a[] = new int[size];    // create array with that size

        System.out.println("Enter Elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements are:");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        sc.close(); // good practice to close Scanner
    }
}
