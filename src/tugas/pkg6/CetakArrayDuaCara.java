/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pkg6;

/**
 *
 * @author ACER
 */
public class CetakArrayDuaCara {
     public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Menggunakan for biasa:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Index " + i + ": " + age[i]);
        }

        System.out.println("\nMenggunakan foreach:");
        for (int a : age) {
            System.out.println(a);
        }
    }
}
