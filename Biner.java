/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
public class Biner {

    String toBiner(int angka) {
        return Integer.toBinaryString(angka);
    }

    public static void main(String[] args) {
        Biner b = new Biner();
        System.out.println("10 dalam biner = " + b.toBiner(10));
    }
}

