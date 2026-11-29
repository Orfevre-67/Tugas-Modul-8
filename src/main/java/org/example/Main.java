package org.example;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.function.Function;

// ============================================================
// Aplikasi GUI Sistem Nilai Mahasiswa (JavaFX)
// ------------------------------------------------------------
// Materi modul yang dipakai:
//  - Modul 1 : variabel, tipe data, array
//  - Modul 2 : pengkondisian (if-else)
//  - Modul 3 : perulangan (for, while)
//  - Modul 4 : function / method (void dan return)
//  - Modul 5 : class, constructor, inheritance
//  - Modul 6 : abstraction, encapsulation, polymorphism, getter/setter
//  - Modul 8 : GUI Programming (JavaFX: Stage, Scene, VBox, HBox,
//              GridPane, event handling setOnAction, CSS)
// ============================================================
public class Main extends Application {

    private static final int JUMLAH_TUGAS = 3;

    // Data mahasiswa (otomatis memperbarui TableView saat berubah)
    private final ObservableList<Mahasiswa> daftar = FXCollections.observableArrayList();

    // Komponen GUI yang diakses oleh banyak method
    private TableView<Mahasiswa> tabel;
    private TextField inputNama;
    private TextField inputNim;
    private TextField inputUts;
    private TextField inputUas;
    private TextField inputCari;
    private final TextField[] inputTugas = new TextField[JUMLAH_TUGAS];   // Array
    private RadioButton rbReguler;
    private RadioButton rbBeasiswa;
    private Label hasil;
    private Label statistik;

    @Override
    public void start(Stage stage) {

        Label judul = new Label("SISTEM NILAI MAHASISWA");
        judul.setFont(Font.font("Arial", 24));
        judul.setTextFill(Color.WHITE);

        // ---------- Form input (GridPane) ----------
        inputNama = buatInput("Masukkan nama");
        inputNim = buatInput("Masukkan NIM");
        inputUts = buatInput("0 - 100");
        inputUas = buatInput("0 - 100");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);

        grid.add(buatLabel("Nama"), 0, 0);
        grid.add(inputNama, 1, 0);
        grid.add(buatLabel("NIM"), 0, 1);
        grid.add(inputNim, 1, 1);

        // Perulangan for untuk membuat 3 input tugas
        for (int i = 0; i < JUMLAH_TUGAS; i++) {
            inputTugas[i] = buatInput("0 - 100");
            grid.add(buatLabel("Nilai Tugas " + (i + 1)), 0, 2 + i);
            grid.add(inputTugas[i], 1, 2 + i);
        }

        grid.add(buatLabel("Nilai UTS"), 0, 5);
        grid.add(inputUts, 1, 5);
        grid.add(buatLabel("Nilai UAS"), 0, 6);
        grid.add(inputUas, 1, 6);

        // RadioButton untuk memilih jenis mahasiswa
        ToggleGroup grupJenis = new ToggleGroup();
        rbReguler = new RadioButton("Reguler");
        rbReguler.setToggleGroup(grupJenis);
        rbReguler.setSelected(true);
        rbReguler.setTextFill(Color.WHITE);
        rbBeasiswa = new RadioButton("Beasiswa (+5)");
        rbBeasiswa.setToggleGroup(grupJenis);
        rbBeasiswa.setTextFill(Color.WHITE);

        grid.add(buatLabel("Jenis"), 0, 7);
        grid.add(new HBox(15, rbReguler, rbBeasiswa), 1, 7);

        // ---------- Tombol + Event Handling (setOnAction) ----------
        Button tombolTambah = new Button("Tambah Mahasiswa");
        Button tombolHapus = new Button("Hapus Semua");

        tombolTambah.setOnAction(event -> tambahMahasiswa());
        tombolHapus.setOnAction(event -> {
            daftar.clear();
            hasil.setText("Semua data sudah dihapus.");
            perbaruiStatistik();
        });

        // ---------- Pencarian berdasarkan NIM ----------
        inputCari = buatInput("Cari berdasarkan NIM");
        Button tombolCari = new Button("Cari");
        tombolCari.setOnAction(event -> cariMahasiswa());

        hasil = new Label("Data mahasiswa akan muncul di sini.");
        hasil.setWrapText(true);
        hasil.setTextFill(Color.WHITE);
        hasil.setFont(Font.font("Arial", 14));

        // ---------- Tabel + statistik ----------
        buatTabel();

        statistik = new Label();
        statistik.setTextFill(Color.WHITE);
        statistik.setFont(Font.font("Arial", 13));
        perbaruiStatistik();

        // ---------- Layout (VBox dan HBox) ----------
        VBox form = new VBox(
                12,
                grid,
                new HBox(10, tombolTambah, tombolHapus),
                new Separator(),
                new HBox(10, inputCari, tombolCari),
                hasil
        );
        form.setPadding(new Insets(25));
        form.setPrefWidth(380);
        form.setMinWidth(380);
        form.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15);" +
                        "-fx-background-radius: 15;"
        );

        VBox panelTabel = new VBox(12, tabel, statistik);
        panelTabel.setPadding(new Insets(10));

        HBox isi = new HBox(25, form, panelTabel);
        isi.setAlignment(Pos.TOP_CENTER);

        VBox root = new VBox(20, judul, isi);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(25));
        root.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to bottom right, #141E30, #243B55);"
        );

        // ---------- Watermark "Kelompok 47" (StackPane menumpuk komponen) ----------
        Label watermark = new Label("Kelompok 47");
        watermark.setFont(Font.font("Arial", FontWeight.BOLD, 90));
        watermark.setTextFill(Color.web("#9CA3AF"));
        watermark.setOpacity(0.25);
        watermark.setRotate(-20);
        watermark.setMouseTransparent(true);   // klik tetap tembus ke komponen di bawahnya

        StackPane tumpukan = new StackPane(root, watermark);

        Scene scene = new Scene(tumpukan, 1050, 700);

        stage.setTitle("Sistem Nilai Mahasiswa - Kelompok 47");
        stage.setScene(scene);
        stage.show();
    }

    // ============================================================
    // Method pembantu pembuat komponen (return type)
    // ============================================================
    private TextField buatInput(String petunjuk) {
        TextField field = new TextField();
        field.setPromptText(petunjuk);
        return field;
    }

    private Label buatLabel(String teks) {
        Label label = new Label(teks);
        label.setTextFill(Color.WHITE);
        return label;
    }

    // Membuat kolom tabel; "isi" adalah fungsi pengambil nilai dari objek Mahasiswa
    private TableColumn<Mahasiswa, String> buatKolom(String judul, double lebar,
                                                     Function<Mahasiswa, String> isi) {
        TableColumn<Mahasiswa, String> kolom = new TableColumn<>(judul);
        kolom.setPrefWidth(lebar);
        kolom.setCellValueFactory(data -> new SimpleStringProperty(isi.apply(data.getValue())));
        return kolom;
    }

    private void buatTabel() {
        tabel = new TableView<>(daftar);
        tabel.setPrefWidth(520);
        tabel.setPrefHeight(480);
        tabel.setPlaceholder(new Label("Belum ada data mahasiswa"));

        tabel.getColumns().add(buatKolom("Nama", 140, m -> m.getNama()));
        tabel.getColumns().add(buatKolom("NIM", 100, m -> m.getNim()));
        tabel.getColumns().add(buatKolom("Jenis", 100, m -> m.getJenis()));
        tabel.getColumns().add(buatKolom("Nilai Akhir", 90, m -> String.format("%.2f", m.hitungNilaiAkhir())));
        tabel.getColumns().add(buatKolom("Grade", 60, m -> m.getGrade()));

        // Klik baris tabel -> tampilkan detail di label hasil
        tabel.getSelectionModel().selectedItemProperty().addListener((obs, lama, baru) -> {
            if (baru != null) {
                hasil.setText(baru.getDetail());
            }
        });
    }

    // ============================================================
    // Logika aplikasi
    // ============================================================
    private void tampilkanError(String pesan) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // Method return type: mengambil dan memvalidasi nilai 0-100
    private double ambilNilai(TextField field, String namaField) {
        double nilai;
        try {
            nilai = Double.parseDouble(field.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nilai " + namaField + " harus berupa angka!");
        }
        if (!(nilai >= 0 && nilai <= 100)) {
            throw new IllegalArgumentException("Nilai " + namaField + " harus 0 sampai 100!");
        }
        return nilai;
    }

    private void tambahMahasiswa() {
        String nama = inputNama.getText().trim();
        String nim = inputNim.getText().trim();

        // Validasi dengan pengkondisian
        if (nama.isEmpty() || nim.isEmpty()) {
            tampilkanError("Nama dan NIM wajib diisi!");
            return;
        }
        if (!nim.matches("\\d+")) {
            tampilkanError("NIM harus berupa angka!");
            return;
        }
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nim)) {
                tampilkanError("NIM " + nim + " sudah terdaftar!");
                return;
            }
        }

        double[] tugas = new double[JUMLAH_TUGAS];
        double uts = 0;
        double uas = 0;
        try {
            for (int i = 0; i < JUMLAH_TUGAS; i++) {
                tugas[i] = ambilNilai(inputTugas[i], "Tugas " + (i + 1));
            }
            uts = ambilNilai(inputUts, "UTS");
            uas = ambilNilai(inputUas, "UAS");
        } catch (IllegalArgumentException e) {
            tampilkanError(e.getMessage());
            return;
        }

        // Polymorphism: variabel bertipe Mahasiswa, objeknya bisa Reguler / Beasiswa
        Mahasiswa mhs;
        if (rbBeasiswa.isSelected()) {
            mhs = new MahasiswaBeasiswa(nama, nim, tugas, uts, uas);
        } else {
            mhs = new MahasiswaReguler(nama, nim, tugas, uts, uas);
        }

        daftar.add(mhs);
        tabel.getSelectionModel().select(mhs);
        hasil.setText(mhs.getDetail());
        bersihkanForm();
        perbaruiStatistik();
    }

    private void bersihkanForm() {
        inputNama.clear();
        inputNim.clear();
        inputUts.clear();
        inputUas.clear();
        for (TextField field : inputTugas) {
            field.clear();
        }
        rbReguler.setSelected(true);
    }

    private void cariMahasiswa() {
        String nim = inputCari.getText().trim();
        boolean ketemu = false;
        int i = 0;

        // Perulangan while: berhenti jika sudah ketemu
        while (i < daftar.size() && !ketemu) {
            if (daftar.get(i).getNim().equals(nim)) {
                tabel.getSelectionModel().select(i);
                tabel.scrollTo(i);
                hasil.setText(daftar.get(i).getDetail());
                ketemu = true;
            }
            i++;
        }

        if (!ketemu) {
            hasil.setText("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        }
    }

    private void perbaruiStatistik() {
        if (daftar.isEmpty()) {
            statistik.setText("Belum ada data.");
            return;
        }

        double total = 0;
        Mahasiswa terbaik = daftar.get(0);
        for (Mahasiswa m : daftar) {
            total += m.hitungNilaiAkhir();
            if (m.hitungNilaiAkhir() > terbaik.hitungNilaiAkhir()) {
                terbaik = m;
            }
        }

        statistik.setText(String.format(
                "Jumlah: %d   |   Rata-rata: %.2f   |   Tertinggi: %s (%.2f)",
                daftar.size(), total / daftar.size(),
                terbaik.getNama(), terbaik.hitungNilaiAkhir()
        ));
    }

    public static void main(String[] args) {
        launch(args);
    }
}