/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
public class Deret {

    void tampilkan(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        int[] angka = {6, 12, 24, 48, 96};
        Deret d = new Deret();
        d.tampilkan(angka);
    }
}
