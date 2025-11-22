import java.util.Scanner;
import java.util.Arrays;

public class ProgramArrayLengkap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = input.nextInt();
        }

        
        int max = arr[0], min = arr[0];
        int posMax = 0, posMin = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; posMax = i; }
            if (arr[i] < min) { min = arr[i]; posMin = i; }
        }

        System.out.println("\nNilai terbesar = " + max + " (index: " + posMax + ")");
        System.out.println("Nilai terkecil = " + min + " (index: " + posMin + ")");

       
        int total = 0;
        for (int x : arr) total += x;
        System.out.println("Total: " + total);
        System.out.println("Rata-rata: " + (double)total/n);

        
        int sumGanjil = 0;
        for (int i = 1; i < n; i += 2) sumGanjil += arr[i];
        System.out.println("Jumlah indeks ganjil: " + sumGanjil);

        
        int sumGenap = 0;
        for (int i = 0; i < n; i += 2) sumGenap += arr[i];
        System.out.println("Jumlah indeks genap: " + sumGenap);

        
        if (total % 2 == 0)
            System.out.println("Total adalah bilangan genap");
        else
            System.out.println("Total adalah bilangan ganjil");

        
        Arrays.sort(arr);
        System.out.println("Array setelah diurutkan:");
        for (int x : arr) System.out.print(x + " ");
    }
}
