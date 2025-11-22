import java.util.Scanner;

public class JumlahMatriks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();

        int[][] matriks = new int[baris][kolom];
        int total = 0;

        System.out.println("\nMasukkan elemen matriks:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("[" + i + "," + j + "] = ");
                matriks[i][j] = input.nextInt();
                total += matriks[i][j];
            }
        }

        System.out.println("\nTotal penjumlahan seluruh elemen = " + total);
    }
}
