package Pertemuan10;

class ProdukProtected {
    protected String judul;
    protected double harga;

    public ProdukProtected(String judul, double harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga;
    }
}

class BukuProtected extends ProdukProtected {
    protected String penulis;

    public BukuProtected(String judul, double harga, String penulis) {
        super(judul, harga);
        this.penulis = penulis;
    }

    @Override
    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga + ", Penulis: " + penulis;
    }
}

class MajalahProtected extends ProdukProtected {
    protected int edisi;

    public MajalahProtected(String judul, double harga, int edisi) {
        super(judul, harga);
        this.edisi = edisi;
    }

    @Override
    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga + ", Edisi: " + edisi;
    }
}

public class Soal4 {
    public static void main(String[] args) {
        ProdukProtected b = new BukuProtected("Pemrograman Java", 85000, "Budi");
        ProdukProtected m = new MajalahProtected("Info Komputer", 35000, 12);

        System.out.println(b.getDetail());
        System.out.println(m.getDetail());
    }
}