package payment;

public class TransferBank implements Pembayaran {
    @Override
    public String getNama() {
        return "Transfer Bank (Virtual Account)";
    }

    @Override
    public String getInstruksi() {
        return """
               1. Pilih menu Transfer Virtual Account pada ATM / Mobile Banking.
               2. Masukkan Nomor VA: 8801928374651234 (Bank Mandiri / BNI / BRI).
               3. Periksa detail tagihan atas nama 'Panitia Ticket Event'.
               4. Selesaikan transaksi sesuai total harga.
               5. Klik tombol 'Konfirmasi & Bayar' untuk menerbitkan e-ticket.
               """;
    }

    @Override
    public String toString() {
        return getNama();
    }
}