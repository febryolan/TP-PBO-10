package Pertemuan10;

class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model Kendaraan: " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Mobil] Model: " + model + " | Nama: " + nama + " | Jenis: " + jenis);
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Pesawat] Model: " + model + " | Nama: " + nama + " | Jenis: " + jenis);
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("[Kapal Laut] Model: " + model + " | Nama: " + nama + " | Jenis: " + jenis);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil("Sedan", "Toyota Camry", "Darat");
        Kendaraan pesawat = new Pesawat("Boeing 737", "Garuda", "Udara");
        Kendaraan kapal = new KapalLaut("Feri", "KM Kelud", "Laut");

        mobil.informasi();
        pesawat.informasi();
        kapal.informasi();
    }
}

