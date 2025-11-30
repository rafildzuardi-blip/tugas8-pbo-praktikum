/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package per8;

/**
 *
 * @author HP
 */
class PersegiPanjang {
    int panjang, lebar;

    PersegiPanjang(int p, int l) {
        panjang = p;
        lebar = l;
    }

    int hitungLuas() {
        return panjang * lebar;
    }
}

public class HitamArea {

    int hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(8, 10);
        PersegiPanjang dalam = new PersegiPanjang(4, 5);

        HitamArea h = new HitamArea();
        System.out.println("Luas bidang hitam = " + h.hitungLuasHitam(luar, dalam));
    }
}
