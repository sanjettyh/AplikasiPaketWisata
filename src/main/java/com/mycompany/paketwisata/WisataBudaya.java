/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paketwisata;

/**
 *
 * @author LENOVO
 */
public class WisataBudaya extends PaketWisata {

    private String daerah;     // Daerah asal budaya
    private String aktivitas;  // Aktivitas budaya (tari, tradisi, kuliner)
    private String pakaian;    // Pakaian adat yang digunakan

    public WisataBudaya(String id, String nama, double harga,
                        String daerah, String aktivitas, String pakaian) {

        super(id, nama, harga);
        this.daerah = daerah;
        this.aktivitas = aktivitas;
        this.pakaian = pakaian;
    }

    // Getter
    public String getDaerah() { return daerah; }
    public String getAktivitas() { return aktivitas; }
    public String getPakaian() { return pakaian; }

    // Override tampilkan info budaya
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Daerah Asal: " + daerah);
        System.out.println("Aktivitas Budaya: " + aktivitas);
        System.out.println("Pakaian Adat: " + pakaian);
    }

    @Override
    public String getKategori() {
        return "Wisata Budaya";
    }
}
