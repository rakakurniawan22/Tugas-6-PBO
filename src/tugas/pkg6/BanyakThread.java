/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pkg6;

/**
 *
 * @author ACER
 */
public class BanyakThread {
     public static void main(String[] args) {
        
        // Thread utama
        System.out.println("Ini adalah thread utama: " + Thread.currentThread().getName());
        
        // Membuat banyak thread anak
        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println("Thread anak berjalan → " + Thread.currentThread().getName());
                }
            });
            t.start();
        }
    }
}
