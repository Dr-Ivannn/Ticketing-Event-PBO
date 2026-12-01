package model;

public class TiketVIP extends Tiket {
    public TiketVIP() { super(150000); }
    @Override public String getKategori() { return "VIP"; }
}