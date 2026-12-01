package payment;

public class EWallet implements Pembayaran {
    @Override
    public String getNama() {
        return "E-Wallet (GoPay / OVO / DANA / ShopeePay)";
    }

    @Override
    public String getInstruksi() {
        return """
               1. Buka aplikasi E-Wallet pilihan Anda (GoPay / OVO / DANA / ShopeePay).
               2. Pilih menu Kirim / Transfer ke Nomor Tujuan: 0812-3456-7890.
               3. Masukkan nominal pembayaran sesuai dengan total harga tiket.
               4. Konfirmasi transaksi menggunakan PIN E-Wallet Anda.
               5. Klik tombol 'Konfirmasi & Bayar' setelah saldo terpotong.
               """;
    }

    @Override
    public String toString() {
        return getNama();
    }
}