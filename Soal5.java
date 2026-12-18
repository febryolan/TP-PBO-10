package Pertemuan10;

class ProdukEncap {
    protected String judul;
    protected double harga;

    public ProdukEncap(String judul, double harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getDetail() {
        return "Judul: " + getJudul() + ", Harga: " + getHarga();
    }
}

class BukuEncap extends ProdukEncap {
    private String penulis;

    public BukuEncap(String judul, double harga, String penulis) {
        super(judul, harga);
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    @Override
    public String getDetail() {
        return "Judul: " + getJudul() + ", Harga: " + getHarga() + ", Penulis: " + getPenulis();
    }
}

class MajalahEncap extends ProdukEncap {
    private int edisi;

    public MajalahEncap(String judul, double harga, int edisi) {
        super(judul, harga);
        this.edisi = edisi;
    }

    public int getEdisi() {
        return edisi;
    }

    public void setEdisi(int edisi) {
        this.edisi = edisi;
    }

    @Override
    public String getDetail() {
        return "Judul: " + getJudul() + ", Harga: " + getHarga() + ", Edisi: " + getEdisi();
    }
}

public class Soal5 {
    public static void main(String[] args) {
        BukuEncap b = new BukuEncap("Pemrograman Java", 85000, "Budi");
        b.setHarga(90000);
        b.setPenulis("Budi Raharjo");

        MajalahEncap m = new MajalahEncap("Info Komputer", 35000, 12);
        m.setEdisi(13);

        System.out.println(b.getDetail());
        System.out.println(m.getDetail());
    }
}