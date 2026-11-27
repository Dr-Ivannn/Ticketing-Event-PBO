package model;

public abstract class Tiket {
    private final int harga;
    protected Tiket(int harga) {
        if (harga < 0) throw new IllegalArgumentException("Harga tidak valid");
        this.harga = harga;
    }
    public int getHarga() { return harga; }
    public abstract String getKategori();
    public long hitungTotal(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus positif");
        return (long) harga * jumlah;
    }
}
