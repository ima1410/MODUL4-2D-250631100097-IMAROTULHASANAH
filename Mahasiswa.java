/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ASUS
 */
class Mahasiswa {
    // Modifier private (data hanya bisa diakses dalam class)
    private String nama;
    private int umur;

    // Constructor
    public Mahasiswa(String nama, int umur) {
        // this keyword untuk membedakan variabel instance dan parameter
        this.nama = nama;
        this.umur = umur;
    }

    // Method public untuk menampilkan data
    public void tampilkanData() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }
}

class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("IMA", 19);
        mhs1.tampilkanData();
    }
}