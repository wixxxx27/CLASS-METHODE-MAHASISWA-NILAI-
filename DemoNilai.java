package NILAI_MAHASISWA;

public class DemoNilai {
    public static void main(String[] args) {
        Nilai n = new Nilai();

        // Isi data sesuai permintaan (tanpa perhitungan otomatis)
        n.setNilai("2410631170069", "Raysha Syawal", 90, 85, 80, 88, 87);

        // Cetak hasil
        n.cetakNilai();
    }
}