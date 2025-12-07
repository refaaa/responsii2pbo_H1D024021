package pert8;

public interface KaryawanKontrak {

    // Method abstrak wajib
    double hitungGaji(int jamKerja);
    void perpanjangKontrak(int durasiBulan);

    // Default method (boleh dioverride)
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}

