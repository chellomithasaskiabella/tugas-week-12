import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SistemAnggotaIO {

    // Membuat method untuk menyimpan data anggota ke file txt.
    public static simpanAnggota (List <anggota> daftarAnggota, String namaFile) {
        try (FileWriter writer = new FileWriter(namaFile)) {         // membuat Try-with-resources agar FileWriter otomatis ditutup
            // Menulis data ke file dengan format : nama;, id;, jenis;, alamat;, noHp
            for (anggota a : daftar) {
                writer.write (a.getNama() + ";" + a.getID() + ";" + a.getJenis() + ";" + a.getAlamat() + ";" + a.getNoHp() + "\n" );
            }
            System.out.println("Data Anggota Berhasil Disimpan Ke " + namaFile);         // Menampilkan pesan jika data berhasil disimpan
        }catch (IOException e) {
            System.out.println("Gagal Menyimpan File " + e.getMessage());       // Menampilkan pesan jika terjadi gagal.
        }
    }

    //Membuat method untuk membaca data dari file
    public static List<anggota> bacaAnggota (String namaFile) {
        List<anggota> hasil = new ArrayList <>();       //Membuat list kosong
        //Membuka file untuk membaca
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;

            while (baris = reader.readLine() !=null) {      // Membaca file selama masih ada isinya.
                if (baris.isBlank()) continue;      //Digunakan untuk jika ada baris kosong akan dilewati

                String[] bagian = baris.split(";");     //Digunakan untuk memisahkan data berdasarkan ";"
                //Menyimpan setiap bagian ke variabel
                String nama = bagian[0];
                String ID = bagian[1];
                String jenis = bagian[2];
                String alamat = bagian[3];
                String noHp = bagian[4];

                hasil.add (new anggota(nama, ID, jenis, alamat, noHp));     // Membuat objek anggota baru
            }
        
        } catch (IOException e) {
            System.out.println("Gagal Membaca File " + e.getMessage());     // Menampilkan pesan jika file gagal dibaca
        }
        
        return hasil;       // Mengembalikan seluruh data anggota
    }
}