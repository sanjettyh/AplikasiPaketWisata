/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paketwisata;

/**
 * @author LENOVO
 */

import java.util.ArrayList;
import java.util.Scanner;

public class AplikasiPaketWisata {

    // list penyimpanan paket wisata
    private static ArrayList<PaketWisata> daftarPaket = new ArrayList<>();

    // list pelanggan
    private static ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n=== MENU APLIKASI PAKET WISATA ===");
            System.out.println("1. Tambah Paket Wisata");
            System.out.println("2. Tampilkan Semua Paket");
            System.out.println("3. Cari Paket Wisata");
            System.out.println("4. Ubah Data Paket");
            System.out.println("5. Pemesanan Pelanggan");
            System.out.println("6. Cek Status Pesanan Pelanggan");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt(); input.nextLine();

            switch (pilihan) {
                case 1 -> tambahPaket();
                case 2 -> tampilkanPaket();
                case 3 -> cariPaket();
                case 4 -> ubahPaket();
                case 5 -> buatPesanan();
                case 6 -> cekPesanan();
                case 7 -> System.out.println("Program selesai.");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 7);
    }

    // =============== MENU 1: TAMBAH PAKET ===============
    public static void tambahPaket() {
        System.out.println("\nPilih Jenis Paket Wisata:");
        System.out.println("1. Wisata Alam");
        System.out.println("2. Wisata Budaya");
        System.out.print("Pilihan: ");
        int jenis = input.nextInt(); input.nextLine();

        System.out.print("ID Paket: ");
        String id = input.nextLine();
        System.out.print("Nama Paket: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble(); input.nextLine();

        PaketWisata p = null;

        if (jenis == 1) {
            System.out.print("Lokasi: ");
            String lokasi = input.nextLine();
            System.out.print("Fasilitas: ");
            String fasilitas = input.nextLine();
            System.out.print("Durasi (jam): ");
            int durasi = input.nextInt(); input.nextLine();

            p = new WisataAlam(id, nama, harga, lokasi, fasilitas, durasi);

        } else if (jenis == 2) {
            System.out.print("Daerah Asal: ");
            String daerah = input.nextLine();
            System.out.print("Aktivitas Budaya: ");
            String aktivitas = input.nextLine();
            System.out.print("Pakaian Adat: ");
            String pakaian = input.nextLine();

            p = new WisataBudaya(id, nama, harga, daerah, aktivitas, pakaian);
        }

        daftarPaket.add(p);
        System.out.println("Paket wisata berhasil ditambahkan!");
    }

    // =============== MENU 2: TAMPILKAN SEMUA ===============
    public static void tampilkanPaket() {
        if (daftarPaket.isEmpty()) {
            System.out.println("Belum ada paket wisata.");
            return;
        }

        System.out.println("\n=== DAFTAR PAKET WISATA ===");
        for (PaketWisata p : daftarPaket) {
            p.tampilkanInfo();
            System.out.println("Kategori: " + p.getKategori());
            System.out.println("---------------------------");
        }
    }

    // =============== MENU 3: CARI PAKET ===============
    public static void cariPaket() {
        System.out.print("Masukkan ID Paket: ");
        String id = input.nextLine();

        for (PaketWisata p : daftarPaket) {
            if (p.getId().equals(id)) {
                System.out.println("Paket ditemukan:");
                p.tampilkanInfo();
                return;
            }
        }
        System.out.println("Paket tidak ditemukan.");
    }

    // =============== MENU 4: UBAH DATA PAKET ===============
    public static void ubahPaket() {
        System.out.print("Masukkan ID Paket yang ingin diubah: ");
        String id = input.nextLine();

        for (PaketWisata p : daftarPaket) {
            if (p.getId().equals(id)) {
                System.out.print("Nama baru: ");
                p.setNama(input.nextLine());
                System.out.print("Harga baru: ");
                p.setHarga(input.nextDouble());
                input.nextLine();
                System.out.println("Data paket berhasil diubah!");
                return;
            }
        }
        System.out.println("Paket wisata tidak ditemukan.");
    }

    // =============== MENU 5: PEMESANAN PELANGGAN ===============
    public static void buatPesanan() {
        System.out.print("ID Pelanggan: ");
        String idPel = input.nextLine();
        System.out.print("Nama Pelanggan: ");
        String nama = input.nextLine();

        Pelanggan pel = new Pelanggan(idPel, nama);

        String lagi;
        do {
            System.out.print("Masukkan ID Paket yang dipesan: ");
            String id = input.nextLine();

            PaketWisata ditemukan = null;
            for (PaketWisata p : daftarPaket) {
                if (p.getId().equals(id)) ditemukan = p;
            }

            if (ditemukan != null) {
                pel.tambahPaket(ditemukan);
                System.out.println("Paket berhasil ditambahkan.");
            } else {
                System.out.println("Paket tidak ditemukan.");
            }

            System.out.print("Tambah paket lain? (y/n): ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        daftarPelanggan.add(pel);

        System.out.println("\n=== PESANAN BERHASIL ===");
        pel.tampilkanPesanan();
        System.out.println("Total Harga: " + pel.hitungTotal());
    }

    // =============== MENU 6: CEK PESANAN PELANGGAN ===============
    public static void cekPesanan() {
        System.out.print("Masukkan ID Pelanggan: ");
        String id = input.nextLine();

        for (Pelanggan pel : daftarPelanggan) {
            if (pel.getStatus().equals("Pesanan Aktif")) {
                System.out.println("Status Pesanan: " + pel.getStatus());
                pel.tampilkanPesanan();
                System.out.println("Total: " + pel.hitungTotal());
                return;
            }
        }
        System.out.println("Pesanan tidak ditemukan.");
    }
}

