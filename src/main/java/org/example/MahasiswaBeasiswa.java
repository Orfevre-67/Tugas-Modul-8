package org.example;

// Inheritance (Modul 5): subclass dari Mahasiswa
public class MahasiswaBeasiswa extends Mahasiswa {

    private static final double BONUS = 5.0;

    public MahasiswaBeasiswa(String nama, String nim, double[] nilaiTugas, double uts, double uas) {
        super(nama, nim, nilaiTugas, uts, uas);
    }

    // Polymorphism (Modul 6): rumus berbeda dari Reguler, ada bonus nilai
    @Override
    public double hitungNilaiAkhir() {
        double nilai = (0.3 * rataRataTugas()) + (0.3 * uts) + (0.4 * uas) + BONUS;
        return Math.min(nilai, 100.0);
    }

    @Override
    public String getJenis() {
        return "Beasiswa";
    }
}