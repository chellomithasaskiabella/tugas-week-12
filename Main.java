import java.util.ArrayList;
import java.util.List;

public class Main {

    //Menambahkan method main untuk titik awal menjalankan program
    public static void main(String[] args) {
        
        List<Anggota> daftarAnggota = new ArrayList<>();       // Membuat List kosong untuk menyimpan data anggota

        // Membuat objek anggota pertama dengan jenis Mahasiswa
        daftarAnggota.add(new Anggota("Rexx", "0001", "Mahasiswa", "Gresik", "08123456789"));
        // Membuat objek anggota kedua dengan jenis Dosen
        daftarAnggota.add(new Anggota("Indah", "3412", "Dosen", "Malang", "08345678901"));
        // Membuat objek anggota ketiga dengan jenis Karyawan
        daftarAnggota.add(new Anggota("Doni", "0001", "Karyawan", "Surabaya", "08585872495"));

        SistemAnggotaIO.simpanAnggota(daftarAnggota, "data.txt");       // Memanggil method simpanAnggota() untuk menyimpan data ke file

        List<Anggota> hasilBaca = SistemAnggotaIO.bacaAnggota("data.txt");  // Membaca kembali data yang ada di file

        System.out.println("======== DATA ANGGOTA ========");        // Menampilkan judul hasil pembacaan file
        //Menampilkan seluruh data anggota yang berhasil dibaca
        for (Anggota a : hasilBaca) {
            System.out.println("Nama    : " + a.getNama());
            System.out.println("ID      : " + a.getID());
            System.out.println("Jenis   : " + a.getJenis());
            System.out.println("Alamat  : " + a.getAlamat());
            System.out.println("No.HP   : " + a.getNoHp());
            System.out.println("--------------------------------");
        }
    }
}