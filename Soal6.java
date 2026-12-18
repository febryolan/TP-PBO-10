package Pertemuan10;

abstract class ProdukAbstrak {
    protected String judul;
    protected double harga;

    public ProdukAbstrak(String judul, double harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public abstract String info();
}

class BukuAbstrak extends ProdukAbstrak {
    private String penulis;

    public BukuAbstrak(String judul, double harga, String penulis) {
        super(judul, harga);
        this.penulis = penulis;
    }

    @Override
    public String info() {
        return "Judul: " + getJudul() + ", Harga: " + getHarga() + ", Penulis: " + penulis;
    }
}

public class Soal6 {
    public static void main(String[] args) {
        BukuAbstrak buku = new BukuAbstrak("Pemrograman Java", 85000, "Budi");
        buku.setHarga(90000);
        System.out.println(buku.info());
    }
}
