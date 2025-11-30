/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
public class Kasir {

    double harga;
    int jumlah;
    double diskon;

    // Constructor 1
    public Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor 2
    public Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor 3
    public Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        total -= total * (diskon / 100);
        return total;
    }

    public static void main(String[] args) {
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 3);
        Kasir k3 = new Kasir(10000, 3, 10);

        System.out.println("Total 1 = " + k1.hitungTotal());
        System.out.println("Total 2 = " + k2.hitungTotal());
        System.out.println("Total 3 = " + k3.hitungTotal());
    }
}
