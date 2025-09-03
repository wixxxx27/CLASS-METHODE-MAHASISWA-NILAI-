package NILAI_MAHASISWA;

public class Nilai {
    String npm;
    String nama;
    double absen, tugas, uts, uas, nilaiAkhir;

    // Method untuk mengisi nilai (langsung set variabel saja)
    public void setNilai(String npm, String nama, double absen, double tugas, double uts, double uas, double nilaiAkhir) {
        this.npm = npm;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
        this.nilaiAkhir = nilaiAkhir;
    }

    // Method untuk menampilkan nilai
    public void cetakNilai() {
        System.out.println("NPM              : " + npm);
        System.out.println("Nama             : " + nama);
        System.out.println("Nilai Absen[10%] : " + absen);
        System.out.println("Nilai Tugas[20%] : " + tugas);
        System.out.println("Nilai UTS[30%]   : " + uts);
        System.out.println("Nilai UAS[40%]   : " + uas);
        System.out.println("Nilai Akhir      : " + nilaiAkhir);
    }
}
