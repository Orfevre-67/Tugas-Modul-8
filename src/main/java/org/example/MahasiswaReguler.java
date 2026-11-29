package org.example;

// Inheritance (Modul 5): subclass dari Mahasiswa
public class MahasiswaReguler extends Mahasiswa {

    public MahasiswaReguler(String nama, String nim, double[] nilaiTugas, double uts, double uas) {
        super(nama, nim, nilaiTugas, uts, uas);
    }

    // Polymorphism (Modul 6)
    @Override
    public double hitungNilaiAkhir() {
        return (0.3 * rataRataTugas()) + (0.3 * uts) + (0.4 * uas);
    }

    @Override
    public String getJenis() {
        return "Reguler";
    }
}