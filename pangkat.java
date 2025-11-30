/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
    public class pangkat {

    int hitungPangkat(int a, int b) {
        int hasil = 1;
        for (int i = 1; i <= b; i++) {
            hasil *= a;
        }
        return hasil;
    }

    public static void main(String[] args) {
        pangkat p = new pangkat();
        System.out.println("3^4 = " + p.hitungPangkat(3, 4));
    }
}

