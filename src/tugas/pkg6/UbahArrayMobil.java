/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pkg6;

/**
 *
 * @author ACER
 */
public class UbahArrayMobil {
     public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        // cari indeks Suzuki
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Honda"; // ubah nilainya
            }
        }

        for (String m : mobil) {
            System.out.println(m);
        }
    }
}
