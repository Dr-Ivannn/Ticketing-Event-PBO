package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaksi {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

    private final String kodeBooking;
    private final LocalDateTime waktuTransaksi;
    private final String namaPembeli;
    private final String kontakPembeli;
    private final Event event;
    private final String kategori;
    private final int jumlah;
    private final long totalHarga;
    private final String metodePembayaran;

    public Transaksi(String kodeBooking, String namaPembeli, String kontakPembeli,
                     Event event, String kategori, int jumlah, long totalHarga,
                     String metodePembayaran) {
        this.kodeBooking = kodeBooking;
        this.waktuTransaksi = LocalDateTime.now();
        this.namaPembeli = namaPembeli;
        this.kontakPembeli = kontakPembeli;
        this.event = event;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.metodePembayaran = metodePembayaran;
    }

    public String getKodeBooking() { return kodeBooking; }
    public LocalDateTime getWaktuTransaksi() { return waktuTransaksi; }
    public String getNamaPembeli() { return namaPembeli; }
    public String getKontakPembeli() { return kontakPembeli; }
    public Event getEvent() { return event; }
    public String getKategori() { return kategori; }
    public int getJumlah() { return jumlah; }
    public long getTotalHarga() { return totalHarga; }
    public String getMetodePembayaran() { return metodePembayaran; }

    @Override
    public String toString() {
        return event.getNama() + " | " + namaPembeli + " | " + waktuTransaksi.format(FORMATTER);
    }
}