package pert7;

public class PaymentTest {
    public static void main(String[] args) {

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");

        // Membuat objek e-wallet
        EWalletPayment payment = new EWalletPayment("OVO", 150000, 50000);

        // 1. Menampilkan saldo awal
        System.out.println("Saldo awal: " + payment.getBalance());

        // 2. Memproses transaksi
        String hasil = payment.processPayment();
        System.out.println(hasil);

        // 3. Menampilkan saldo akhir
        System.out.println("Sisa saldo: " + payment.getBalance());

        // 4. Detail transaksi
        System.out.println("Detail Transaksi: " + payment.getPaymentDetails());
    }
}
