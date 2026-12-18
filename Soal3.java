package Pertemuan10;

class Produk {
    public String judul;
    public double harga;

    public Produk(String judul, double harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga;
    }
}

class Buku extends Produk {
    public String penulis;

    public Buku(String judul, double harga, String penulis) {
        super(judul, harga);
        this.penulis = penulis;
    }

    @Override
    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga + ", Penulis: " + penulis;
    }
}

class Majalah extends Produk {
    public int edisi;

    public Majalah(String judul, double harga, int edisi) {
        super(judul, harga);
        this.edisi = edisi;
    }

    @Override
    public String getDetail() {
        return "Judul: " + judul + ", Harga: " + harga + ", Edisi: " + edisi;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Produk b = new Buku("Pemrograman Java", 85000, "Budi");
        Produk m = new Majalah("Info Komputer", 35000, 12);

        System.out.println(b.getDetail());
        System.out.println(m.getDetail());
    }
}