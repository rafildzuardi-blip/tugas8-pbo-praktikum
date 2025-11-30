/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
public class DataNilai {

    int[] nilai;

    DataNilai(int[] nilai) {
        this.nilai = nilai;
    }

    double hitungRata() {
        int total = 0;
        for (int x : nilai) total += x;
        return total / (double) nilai.length;
    }

    public static void main(String[] args) {
        int[] data = {80, 90, 75, 85};

        DataNilai dn = new DataNilai(data);
        System.out.println("Rata-rata = " + dn.hitungRata());
    }
}

