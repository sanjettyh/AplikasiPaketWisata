/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paketwisata;

/**
 *
 * @author LENOVO
 */
public class WisataAlam extends PaketWisata {

    // Atribut khusus paket wisata alam
    private String lokasi;         // Lokasi wisata alam
    private String fasilitas;      // Fasilitas utama (misal: rafting, camping)
    private int durasiJam;         // Durasi wisata dalam jam

    // Constructor → menggabungkan atribut superclass & subclass
    public WisataAlam(String id, String nama, double harga,
                      String lokasi, String fasilitas, int durasiJam) {
        super(id, nama, harga); // memanggil constructor superclass
        this.lokasi = lokasi;
        this.fasilitas = fasilitas;
        this.durasiJam = durasiJam;
    }

    // Getter
    public String getLokasi() { return lokasi; }
    public String getFasilitas() { return fasilitas; }
    public int getDurasiJam() { return durasiJam; }

    // Override method untuk menampilkan info lengkap wisata alam
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // tampilkan info dasar dari PaketWisata
        System.out.println("Lokasi: " + lokasi);
        System.out.println("Fasilitas: " + fasilitas);
        System.out.println("Durasi: " + durasiJam + " Jam");
    }

    // override kategori
    @Override
    public String getKategori() {
        return "Wisata Alam";
    }
}
