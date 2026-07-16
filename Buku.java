public class Buku {
    private String kodeBuku;
    private String judul;
    private String kategori;
    private int stok;

    public Buku(String kodeBuku, String judul, String kategori, int stok) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.kategori = kategori;
        this.stok = stok;
    }

    public String getKodeBuku() {
        return kodeBuku;
    }

    public void  setKodeBuku(String kodeBuku) {
        this.kodeBuku = kodeBuku;
    }


    public String getJudul() {
        return judul;
    }

    public void  setJudul(String judul) {
        this.judul = judul;
    }

    public String getKategori() {
        return kategori;
    }

    public void  setKategori(String kategori) {
        this.kategori = kategori;
    }

     public int getStok() {
        return stok;
    }

    public void  setStok(int stok) {
        this.stok = stok;
    }

}
