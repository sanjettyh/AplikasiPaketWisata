/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paketwisata;

/**
 *
 * @author LENOVO
 */
public class PaketWisata {

    // Atribut private (encapsulation) → hanya bisa diakses lewat getter/setter
    private String id;      // ID unik paket wisata
    private String nama;    // Nama paket wisata
    private double harga;   // Harga paket wisata

    // Constructor → membuat objek paket wisata dengan data awal
    public PaketWisata(String id, String nama, double harga) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter untuk mengambil data
    public String getId() { return id; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    // Setter untuk mengubah nilai
    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }

    // Method untuk menampilkan info dasar paket wisata
    public void tampilkanInfo() {
        System.out.println("ID: " + id + " | Nama Paket: " + nama + " | Harga: " + harga);
    }

    // Method kategori (akan di-override oleh subclass)
    public String getKategori() {
        return "Paket Wisata Umum";
    }
}