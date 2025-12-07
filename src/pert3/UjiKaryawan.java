package pert3;

class UjiKaryawan {
    public static void main(String[] args) {
        // Header
        System.out.println("=== DATA KARYAWAN TECHMAJU ===");

        // Objek Karyawan (Budi)
        Karyawan budi = new Karyawan("Budi Santoso", 4000000.0);

        // Tampilkan info Karyawan
        System.out.println("Status: Karyawan Biasa");
        budi.tampilInfo();

        System.out.println();

        // Objek Manajer (Siti)
        Manajer siti = new Manajer("Siti Aminah", 6000000.0, 2500000.0);

        // Tampilkan info Manajer
        System.out.println("Status: Manajer");
        siti.tampilInfo();
    }
}
