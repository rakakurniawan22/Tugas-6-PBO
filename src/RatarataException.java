import java.util.Scanner;

public class RatarataException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah data: ");
            int n = input.nextInt();

            int[] data = new int[n];
            int total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Data ke-" + (i+1) + ": ");
                data[i] = input.nextInt();
                total += data[i];
            }

            double rata = (double) total / n;
            System.out.println("\nRata-rata: " + rata);
        } catch (Exception e) {
            System.out.println("Input harus berupa angka! Error: " + e);
        }
    }
}
