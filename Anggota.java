public class Anggota{

    private String nama;        // Variabel untuk menyimpan nama anggota.
    private String ID;      // Variabel untuk menyimpan ID anggota(NIM,NIP,NIDN).
    private String jenis;       // Variabel untuk menyimpan jenis anggota (Mahasiswa, Dosen, Karyawan).
    private String alamat;
    private String noHp;

    //membuat constructor untuk menginisialisasi nilai ketika objek dibuat.
    public Anggota (String nama, String ID, String jenis, String alamat, String noHp) {
    this.nama = nama;       //Keyword "this" digunakan untuk membedakan variabel atribut dengan parameter.
    this.ID = ID;
    this.jenis = jenis;
    this.alamat = alamat;
    this.noHp = noHp;
    }

    //Membuat method Getter (mengambil nilai)
    public String getNama() {
        return nama;
    }
    public String getID() {
        return ID;
    }
    public String getJenis() {
        return jenis;
    }
    public String getAlamat() {
        return alamat;
    }
    public String getNoHp() {
        return noHp;
    }

}