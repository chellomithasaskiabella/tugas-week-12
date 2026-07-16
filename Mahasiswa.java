public class Mahasiswa extends Anggota {
    private String prodi; // Atribut spesifik mahasiswa

    // Constructor Mahasiswa
    public Mahasiswa(String nama, String ID, String alamat, String noHp, String prodi) {
        // super() digunakan untuk memanggil constructor dari kelas induk (Anggota)
        super(nama, ID, "Mahasiswa", alamat, noHp); 
        this.prodi = prodi;
    }

    // Getter khusus Mahasiswa
    public String getProdi() {
        return prodi;
    }
}
