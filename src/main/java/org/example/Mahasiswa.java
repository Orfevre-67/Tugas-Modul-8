package org.example;

// ---------- Abstract class (Abstraction - Modul 6) ----------
public abstract class Mahasiswa {

    // Encapsulation: atribut private / protected
    private String nama;
    protected String nim;
    protected double[] nilaiTugas;   // Array (Modul 1)
    protected double uts;
    protected double uas;

    // Constructor (Modul 5)
    public Mahasiswa(String nama, String nim, double[] nilaiTugas, double uts, double uas) {
        this.nama = nama;
        this.nim = nim;
        this.nilaiTugas = nilaiTugas;
        this.uts = uts;
        this.uas = uas;
    }

    // Getter dan Setter (Modul 6)
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    // Method return type + perulangan for (Modul 3 dan 4)
    public double rataRataTugas() {
        double total = 0;
        for (int i = 0; i < nilaiTugas.length; i++) {
            total += nilaiTugas[i];
        }
        return total / nilaiTugas.length;
    }

    // Pengkondisian if-else (Modul 2)
    public String tentukanGrade(double nilai) {
        if (nilai >= 85) {
            return "A";
        } else if (nilai >= 70) {
            return "B";
        } else if (nilai >= 55) {
            return "C";
        } else if (nilai >= 40) {
            return "D";
        } else {
            return "E";
        }
    }

    public String getGrade() {
        return tentukanGrade(hitungNilaiAkhir());
    }

    // Abstract method: wajib di-override oleh class anak (Polymorphism)
    public abstract double hitungNilaiAkhir();

    public abstract String getJenis();

    // Mengembalikan teks detail untuk ditampilkan di GUI
    public String getDetail() {
        double akhir = hitungNilaiAkhir();
        return "DETAIL MAHASISWA\n\n"
                + "Nama: " + nama + "\n"
                + "NIM: " + nim + "\n"
                + "Jenis: " + getJenis() + "\n"
                + String.format("Rata-rata Tugas: %.2f%n", rataRataTugas())
                + String.format("UTS / UAS: %.1f / %.1f%n", uts, uas)
                + String.format("Nilai Akhir: %.2f%n", akhir)
                + "Grade: " + tentukanGrade(akhir);
    }
}