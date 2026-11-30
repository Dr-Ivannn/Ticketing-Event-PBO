package payment;

public class QRIS implements Pembayaran {
    @Override
    public String getNama() {
        return "QRIS";
    }

    @Override
    public String getInstruksi() {
        return """
               1. Buka aplikasi mobile banking atau dompet digital Anda.
               2. Pilih menu Scan QRIS.
               3. Arahkan kamera ke kode QRIS Panitia Event (NMID: ID1026444692198).
               4. Pastikan nominal sesuai total tagihan, lalu masukkan PIN Anda.
               5. Klik tombol 'Konfirmasi & Bayar' setelah pembayaran berhasil.
               """;
    }

    @Override
    public String toString() {
        return getNama();
    }
}