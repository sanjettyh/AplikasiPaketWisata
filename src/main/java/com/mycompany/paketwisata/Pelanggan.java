/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paketwisata;

/**
 *
 * @author LENOVO
 */

import java.time.LocalDate;
import java.util.ArrayList;

public class Pelanggan {

    private String idPelanggan;         // ID unik pelanggan
    private String namaPelanggan;       // Nama pelanggan
    private LocalDate tanggalPesan;     // Tanggal pemesanan
    private ArrayList<PaketWisata> pesanan; // daftar paket wisata (composition)

    // Constructor
    public Pelanggan(String id, String nama) {
        this.idPelanggan = id;
        this.namaPelanggan = nama;
        this.tanggalPesan = LocalDate.now();
        this.pesanan = new ArrayList<>();
    }

    // Tambah paket wisata ke pesanan
    public void tambahPaket(PaketWisata p) {
        pesanan.add(p);
    }

    // hitung total harga keseluruhan
    public double hitungTotal() {
        double total = 0;
        for (PaketWisata p : pesanan) {
            total += p.getHarga();
        }
        return total;
    }

    // Cek status pesanan
    public String getStatus() {
        return pesanan.isEmpty() ? "Belum Memesan Paket" : "Pesanan Aktif";
    }

    // tampilkan detail pesanannya
    public void tampilkanPesanan() {
        System.out.println("\n==== DATA PESANAN PELANGGAN ====");
        System.out.println("ID Pelanggan : " + idPelanggan);
        System.out.println("Nama         : " + namaPelanggan);
        System.out.println("Tanggal Pesan: " + tanggalPesan);

        if (pesanan.isEmpty()) {
            System.out.println("Belum ada paket yang dipesan.");
            return;
        }

        System.out.println("\n=== LIST PAKET WISATA ===");
        for (PaketWisata p : pesanan) {
            p.tampilkanInfo();
            System.out.println("--------------------------");
        }
    }
}
