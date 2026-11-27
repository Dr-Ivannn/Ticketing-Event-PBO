package model;

public class Event {
    private final String nama;
    private final String tanggal;
    private final String lokasi;
    private int kuotaVip;
    private int kuotaReguler;

    public Event(String nama, String tanggal, String lokasi, int kuotaVip, int kuotaReguler) {
        if (kuotaVip < 0 || kuotaReguler < 0) throw new IllegalArgumentException("Kuota tidak valid");
        this.nama = nama;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.kuotaVip = kuotaVip;
        this.kuotaReguler = kuotaReguler;
    }
    public String getNama() { return nama; }
    public String getTanggal() { return tanggal; }
    public String getLokasi() { return lokasi; }
    public int getKuotaVip() { return kuotaVip; }
    public int getKuotaReguler() { return kuotaReguler; }
    // TODO: buat method untuk memeriksa dan mengurangi kuota setelah pembayaran sukses.
    @Override
    public String toString() { return nama + " | " + tanggal + " | " + lokasi; }
}
