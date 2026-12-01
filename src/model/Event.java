package model;

public class Event {
    private final String nama;
    private final String tanggal;
    private final String lokasi;
    private int kuotaVip;
    private int kuotaReguler;

    public Event(String nama, String tanggal, String lokasi, int kuotaVip, int kuotaReguler) {
        if (kuotaVip < 0 || kuotaReguler < 0) {
            throw new IllegalArgumentException("Kuota tidak valid");
        }
        this.nama = nama;
        this.tanggal = tanggal;
        this.lokasi = lokasi;
        this.kuotaVip = kuotaVip;
        this.kuotaReguler = kuotaReguler;
    }

    public String getNama() { return nama; }
    public String getTanggal() { return tanggal; }
    public String getLokasi() { return lokasi; }

    public int getSisaKuota(String kategori) {
        if ("VIP".equalsIgnoreCase(kategori)) {
            return kuotaVip;
        } else if ("Reguler".equalsIgnoreCase(kategori)) {
            return kuotaReguler;
        }
        return 0;
    }

    public boolean cekKuota(String kategori, int jumlah) {
        return jumlah > 0 && getSisaKuota(kategori) >= jumlah;
    }

    public void kurangiKuota(String kategori, int jumlah) {
        if (!cekKuota(kategori, jumlah)) {
            throw new IllegalStateException("Kuota kategori " + kategori + " tidak mencukupi.");
        }
        if ("VIP".equalsIgnoreCase(kategori)) {
            kuotaVip -= jumlah;
        } else if ("Reguler".equalsIgnoreCase(kategori)) {
            kuotaReguler -= jumlah;
        }
    }

    @Override
    public String toString() {
        return nama + " | " + tanggal + " | " + lokasi;
    }
}