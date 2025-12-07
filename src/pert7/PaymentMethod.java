package pert7;

public interface PaymentMethod {

    // Memproses transaksi pembayaran
    String processPayment();

    // Mengembalikan informasi detail pembayaran
    String getPaymentDetails();

    // Mengembalikan biaya transaksi (misal: 2000)
    double getTransactionFee();

    // Mengembalikan saldo pengguna
    double getBalance();
}

