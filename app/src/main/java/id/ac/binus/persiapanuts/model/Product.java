package id.ac.binus.persiapanuts.model;

public class Product {
    private int image;
    private String nama;
    private String harga;

    public Product(int image, String nama, String harga) {
        this.image = image;
        this.nama = nama;
        this.harga = harga;
    }

    public int getImage() {
        return image;
    }

    public String getNama() {
        return nama;
    }

    public String getHarga() {
        return harga;
    }
}
