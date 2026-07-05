import java.util.ArrayList;
import java.util.List;

public class Main {

    //Menambahkan method main untuk titik awal menjalankan program
    public static void main(String[] args) {
        
        List<anggota> daftarAnggota = new ArrayList<>();       // Membuat List kosong untuk menyimpan data anggota

        // Membuat objek anggota pertama dengan jenis Mahasiswa
        daftarAnggota.add(new anggota("Rexx", "0001", "Mahasiswa", "Gresik", "08123456789"));
        // Membuat objek anggota kedua dengan jenis Dosen
        daftarAnggota.add(new anggota("Indah", "3412", "Dosen", "Malang", "08345678901"));
        // Membuat objek anggota ketiga dengan jenis Karyawan
        daftarAnggota.add(new anggota("Doni", "0001", "Karyawan", "Surabaya", "08585872495"));

        SistemAnggotaIO.simpanAnggota(daftarAnggota, "data.txt");       // Memanggil method simpanAnggota() untuk menyimpan data ke file

        
    }
}