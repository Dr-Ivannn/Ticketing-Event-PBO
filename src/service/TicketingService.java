package service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import model.Event;
import model.Tiket;
import model.TiketReguler;
import model.TiketVIP;
import model.Transaksi;
import payment.EWallet;
import payment.Pembayaran;
import payment.QRIS;
import payment.TransferBank;

public class TicketingService {
    private final List<Event> events = new ArrayList<>();
    private final List<Transaksi> riwayatTransaksi = new ArrayList<>();
    private final List<Pembayaran> metodePembayaran = List.of(
            new QRIS(),
            new TransferBank(),
            new EWallet()
    );

    public TicketingService() {
        events.add(new Event("Festival Kampus", "12 Desember 2026", "Surakarta", 20, 100));
        events.add(new Event("Semar Night", "10 Desember 2026", "Surakarta", 15, 80));
        events.add(new Event("Orchestra Dramok", "14 Desember 2026", "Surakarta", 1, 10));
        events.add(new Event("JMK48 Solo Festival 2026", "18 Desember 2026", "Rektorat UNS", 10, 50));
        events.add(new Event("Lil Nas World Tour in Solo Raya", "16 Desember 2026", "Solo TechnoPark", 15, 60));
        events.add(new Event("Festival Lomba Cukur by Rusdi Barbershop", "15 Desember 2026", "UNS", 20, 100));
    }

    public List<Event> getEvents() {
        return List.copyOf(events);
    }

    public List<Pembayaran> getMetodePembayaran() {
        return metodePembayaran;
    }

    public List<Transaksi> getRiwayatTransaksi() {
        return List.copyOf(riwayatTransaksi);
    }

    public Tiket buatTiket(String kategori) {
        if ("VIP".equalsIgnoreCase(kategori)) {
            return new TiketVIP();
        } else if ("Reguler".equalsIgnoreCase(kategori)) {
            return new TiketReguler();
        }
        throw new IllegalArgumentException("Kategori tiket tidak dikenal: " + kategori);
    }

    public void validasiPesanan(Event event, String kategori, int jumlah,
                                String namaPembeli, String kontakPembeli) {
        if (event == null) {
            throw new IllegalArgumentException("Silakan pilih event terlebih dahulu.");
        }
        if (namaPembeli == null || namaPembeli.isBlank() || kontakPembeli == null || kontakPembeli.isBlank()) {
            throw new IllegalArgumentException("Silakan lengkapi Nama Lengkap dan Email / No. WhatsApp terlebih dahulu.");
        }
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tiket minimal 1.");
        }
        if (!event.cekKuota(kategori, jumlah)) {
            throw new IllegalStateException("Maaf, kuota tiket untuk kategori " + kategori + " tidak mencukupi.");
        }
    }

    private String generateKodeBooking() {
        String acak = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String acik = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "TIX-"+ acak + "-" + acik;
    }

    public Transaksi prosesPesanan(Event event, Tiket tiket, int jumlah,
                                   String namaPembeli, String kontakPembeli,
                                   Pembayaran pembayaran) {
        if (tiket == null || pembayaran == null) {
            throw new IllegalArgumentException("Tiket atau metode pembayaran belum dipilih.");
        }
        validasiPesanan(event, tiket.getKategori(), jumlah, namaPembeli, kontakPembeli);

        long totalHarga = tiket.hitungTotal(jumlah);
        event.kurangiKuota(tiket.getKategori(), jumlah);

        Transaksi transaksi = new Transaksi(
                generateKodeBooking(),
                namaPembeli.trim(),
                kontakPembeli.trim(),
                event,
                tiket.getKategori(),
                jumlah,
                totalHarga,
                pembayaran.getNama()
        );

        riwayatTransaksi.add(transaksi);
        return transaksi;
    }
}