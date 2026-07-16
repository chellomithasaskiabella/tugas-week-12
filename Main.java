import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    //Menambahkan method main untuk titik awal menjalankan program
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);     // Membuat Scanner untuk menerima input dari pengguna
        List<Anggota> daftarAnggota = new ArrayList<>();       // Membuat List untuk menyimpan data anggota
        List<Buku> daftarBuku = new ArrayList<>();       // Membuat List untuk menyimpan data buku

        daftarAnggota.add(new Mahasiswa("Rexx", "0001", "Mahasiswa", "Gresik", "08123456789"));
        daftarAnggota.add(new Dosen("Indah", "3412", "Dosen", "Malang", "08345678901"));

        daftarBuku.add(new Buku("B001", "Vampir", "Horor", 10));
        daftarBuku.add(new Buku("L012", "Novel", "Fiksi", 15));
        int pilihan;        // membuat variabel untu menyimpan pilihan

        do {        // Perulangan do-while digunakan agar menu minimal tampil satu kali
            System.out.println("===== SISTEM PERPUSTAKAAN UISI =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tambah Anggota");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku (Hitung Denda)");
            System.out.println("5. Tampilkan Semua Buku");
            System.out.println("6. Tampilkan Semua Anggota");
            System.out.println("7. Simpan Data ke File");
            System.out.println("8. Muat Data dari File");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();      // Menerima input pilihan menu

            switch (pilihan) {      // Menjalankan menu sesuai pilihan pengguna
                case 1:
                    System.out.println("=== Menu Tambahkan Buku ===");      // Menampilkan judul menu tambah buku
                    input.nextLine();       // Membersihkan karakter newline yang masih tersisa
                    // Meminta pengguna memasukkan kode buku
                    System.out.print("Masukkan Kode Buku : ");
                    String kodeBuku = input.nextLine();
                    // Meminta pengguna memasukkan judul buku
                    System.out.print("Masukkan Judul Buku : ");
                    String judul = input.nextLine();
                    // Meminta pengguna memasukkan kategori buku
                    System.out.print("Masukkan Kategori Buku : ");
                    String kategori = input.nextLine();
                    // Meminta pengguna memasukkan jumlah stok buku
                    System.out.print("Masukkan Stok Buku : ");
                    int stok = input.nextInt();
                    Buku bukuBaru = new Buku(kodeBuku, judul, kategori, stok);      // Membuat objek Buku baru
                    daftarBuku.add(bukuBaru);       // Menambahkan buku ke dalam daftar buku
                    break;

                case 2:
                    System.out.println("=== Menu Tambahkan Anggota ===");
                    input.nextLine();
                    System.out.print("Masukkan Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan ID : ");
                    String id = input.nextLine();

                    System.out.print("Masukkan Jenis (Mahasiswa/Dosen) : ");
                    String jenis = input.nextLine();

                    System.out.print("Masukkan Alamat : ");
                    String alamat = input.nextLine();

                    System.out.print("Masukkan No HP : ");
                    String noHp = input.nextLine();

                    Anggota anggotaBaru = new Anggota(nama, id, jenis, alamat, noHp);
                    daftarAnggota.add(anggotaBaru);
                    break;

                case 3:
                    System.out.println("Menu Pinjam Buku");
                    input.nextLine(); // Clear buffer/line
                    System.out.print("Masukkan ID Anggota Peminjam: ");
                    String idPeminjam = input.nextLine();
                    System.out.print("Masukkan Kode Buku yang Ingin Dipinjam: ");
                    String kodePinjam = input.nextLine();

                    Anggota peminjam = null;            // Pencarian Anggota
                    for (Anggota a : daftarAnggota) {
                        if (a.getID().equals(idPeminjam)) {
                            peminjam = a;
                            break;
                        }
                    }

                    Buku bukuDipinjam = null;           // Pencarian Buku
                    for (Buku b : daftarBuku) {
                        if (b.getKodeBuku().equals(kodePinjam)) {
                            bukuDipinjam = b;
                            break;
                        }
                    }

                    if (peminjam == null) {         // Konsekuesi Logika Validasi
                        System.out.println("Error: ID Anggota tidak ditemukan!");
                    } else if (bukuDipinjam == null) {
                        System.out.println("Error: Kode buku tidak terdaftar!");
                    } else if (bukuDipinjam.getStok() <= 0) {
                        System.out.println("Error: Stok buku '" + bukuDipinjam.getJudul() + "' sedang kosong!");        // Memastikan ketersediaan stok buku fisik
                    } else {
                        bukuDipinjam.setStok(bukuDipinjam.getStok() - 1);       // Jika lolos semua validasinya, kurangi stok buku sebanyak 1
                        System.out.println("Sukses! Buku '" + bukuDipinjam.getJudul() + "' berhasil dipinjam oleh " + peminjam.getNama());
                    }
                    break;

                case 4:
                    System.out.println("Menu Kembalikan Buku");
                    input.nextLine();
                    System.out.print("Masukkan Kode Buku yang Dikembalikan : ");
                    String kodeKembali = input.nextLine();
                    
                    Buku bukuDikembalikan = null;
                    for (Buku b : daftarBuku) {
                        if (b.getKodeBuku().equals(kodeKembali)) {
                            bukuDikembalikan = b;
                            break;
                        }
                    }
                    if (bukuDikembalikan == null) {
                        System.out.println("Buku tidak dikenali atau salah kode!");
                    } else {
                        bukuDikembalikan.setStok(bukuDikembalikan.getStok() + 1); // menambahkan stok kembali
                        System.out.print("Masukkan keterlambatan pengembalian (dalam hari, ketik 0 jika tepat waktu): ");
                        int hariTerlambat = input.nextInt();
                        
                        int dendaPerHari = 2000;        // Menghitung denda misal per hari Rp 2.000
                        int totalDenda = hariTerlambat * dendaPerHari;
                        
                        System.out.println("Buku '" + bukuDikembalikan.getJudul() + "' berhasil dikembalikan.");
                        if (totalDenda > 0) {
                            System.out.println("Anda terlambat " + hariTerlambat + " hari. Total Denda: Rp " + totalDenda);
                        } else {
                            System.out.println("Terima kasih telah mengembalikan tepat waktu!");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Menu Tampilkan Semua Buku");
                    if (daftarBuku.isEmpty()) {
                        System.out.println("Belum ada data buku.");
                    } else {
                        for (Buku b : daftarBuku) {
                            System.out.println("Kode Buku : " + b.getKodeBuku());
                            System.out.println("Judul     : " + b.getJudul());
                            System.out.println("Kategori  : " + b.getKategori());
                            System.out.println("Stok      : " + b.getStok());
                            System.out.println("----------------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Menu Tampilkan Semua Anggota");

                    for(Anggota a : daftarAnggota){
                        System.out.println("Nama    : " + a.getNama());
                        System.out.println("ID      : " + a.getID());
                        System.out.println("Jenis   : " + a.getJenis());
                        System.out.println("Alamat  : " + a.getAlamat());
                        System.out.println("No HP   : " + a.getNoHp());
                        System.out.println("----------------------------");
                    }
                    break;

                case 7:
                    System.out.println("Menu Simpan Data ke File");
                    SistemAnggotaIO.simpanAnggota(daftarAnggota, "data_anggota.txt");
                    BukuFileIO.simpanKeFile(daftarBuku, "data_buku.txt");
                    break;

                case 8:
                    System.out.println("Menu Muat Data dari File");
                    daftarAnggota = SistemAnggotaIO.bacaAnggota("data.txt");
                    //daftarBuku = BukuFileIO.bacaDariFile("data_buku.txt");
                    System.out.println("Data berhasil dimuat");
                    break;

                case 0:
                    System.out.println("Terimakasih Sudah Menggunakan Layanan UISI");

                    break;
            
                default:
                    System.out.println("Pilihan Menu Tidak Tersedia");
                    break;
            }

        } while (pilihan != 0);

        input.close();      // Menutup Scanner

    }        

}