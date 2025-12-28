import java.util.Scanner; // Digunakan untuk input menu

public class MainApp {
    public static void main(String[] args) {

        // Scanner untuk membaca input user
        Scanner sc = new Scanner(System.in);

        // Object service untuk memanggil operasi CRUD
        PeminjamanService service = new PeminjamanService();

        int pilih;

        // Perulangan menu selama user belum memilih keluar
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN INVENTARIS ===");
            System.out.println("1. Tambah Peminjaman");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Hapus Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            // Membaca pilihan menu
            pilih = sc.nextInt();
            sc.nextLine(); // membersihkan buffer

            // Percabangan untuk menentukan aksi
            switch (pilih) {
                case 1 -> service.tambah();  // Memanggil fungsi tambah
                case 2 -> service.tampil();  // Menampilkan data
                case 3 -> service.cari();    // Mencari data
                case 4 -> service.hapus();   // Menghapus data
            }

        } while (pilih != 0); // Berhenti jika pilih 0

        // Pesan penutup program
        System.out.println("Program selesai.");
    }
}
