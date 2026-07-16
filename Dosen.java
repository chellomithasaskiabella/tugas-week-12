public class Dosen extends Anggota {
    private String mataKuliah; // Atribut spesifik dosen

    // Constructor Dosen
    public Dosen(String nama, String ID, String alamat, String noHp, String mataKuliah) {
        // Otomatis mengisi parameter 'jenis' di Anggota dengan teks "Dosen"
        super(nama, ID, "Dosen", alamat, noHp); 
        this.mataKuliah = mataKuliah;
    }

    // Getter khusus Dosen
    public String getMataKuliah() {
        return mataKuliah;
    }
}