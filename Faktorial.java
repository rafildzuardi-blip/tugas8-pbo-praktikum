/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
    public class Faktorial {
    
    int hitungFaktorial(int n) {
        int hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Faktorial f = new Faktorial();
        int n = 5;
        System.out.println("Faktorial dari " + n + " = " + f.hitungFaktorial(n));
    }
}

