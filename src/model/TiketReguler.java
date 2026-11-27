package model;

public class TiketReguler extends Tiket {
    public TiketReguler() { super(75000); }
    @Override public String getKategori() { return "Reguler"; }
}
