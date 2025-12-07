package pert8;

public class UjiSDM {
    public static void main(String[] args) {

        System.out.println("=== PENGUJIAN PROGRAMMER MAGANG ===\n");

        // Membuat objek ProgrammerMagang
        ProgrammerMagang pm = new ProgrammerMagang("Andi", 50000.0, "1234");

        // Menghitung gaji
        pm.hitungGaji(160);

        // Status cuti
        System.out.println("Status Cuti: " + pm.getStatusCuti());

        // Login gagal
        pm.login("9999");

        // Login berhasil
        pm.login("1234");

        // Role akses
        System.out.println("Role Akses: " + pm.getRoleAkses());

        // Perpanjang kontrak
        pm.perpanjangKontrak(6);

        // Logout
        pm.logout();
    }
}

