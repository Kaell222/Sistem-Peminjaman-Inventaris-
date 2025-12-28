import java.sql.*;              // Import library JDBC untuk koneksi database
import java.util.Scanner;       // Digunakan untuk input dari user melalui console

public class PeminjamanService implements CrudService {

    // Membuat koneksi ke database menggunakan class Koneksi
    Connection conn = Koneksi.getConnection();

    // Scanner untuk menerima input dari user
    Scanner sc = new Scanner(System.in);

    // Menambahkan Data
    @Override
    public void tambah() {
        try {
            // Meminta input nama peminjam
            System.out.print("Nama Peminjam: ");
            String nama = sc.nextLine();

            // Meminta input nama barang
            System.out.print("Nama Barang: ");
            String barang = sc.nextLine();

            // Query SQL untuk memasukkan data user ke tabel users
            String sqlUser = "INSERT INTO users(nama, peran) VALUES (?, 'Mahasiswa')";
            PreparedStatement psUser = conn.prepareStatement(
                    sqlUser, Statement.RETURN_GENERATED_KEYS
            );

            // Mengisi parameter query dengan nama peminjam
            psUser.setString(1, nama);

            // Menjalankan perintah INSERT
            psUser.executeUpdate();

            // Mengambil ID user yang baru saja dibuat
            ResultSet rsUser = psUser.getGeneratedKeys();
            rsUser.next();
            int userId = rsUser.getInt(1);

            // Query SQL untuk memasukkan data inventaris
            String sqlBarang = "INSERT INTO inventaris(nama_barang, tersedia) VALUES (?, 0)";
            PreparedStatement psBarang = conn.prepareStatement(
                    sqlBarang, Statement.RETURN_GENERATED_KEYS
            );

            // Mengisi parameter nama barang
            psBarang.setString(1, barang);
            psBarang.executeUpdate();

            // Mengambil ID inventaris
            ResultSet rsBarang = psBarang.getGeneratedKeys();
            rsBarang.next();
            int barangId = rsBarang.getInt(1);

            // Query SQL untuk mencatat transaksi peminjaman
            String sqlPinjam =
                    "INSERT INTO peminjaman(user_id, inventaris_id, tanggal) VALUES (?, ?, NOW())";

            PreparedStatement psPinjam = conn.prepareStatement(sqlPinjam);

            // Mengisi foreign key user dan inventaris
            psPinjam.setInt(1, userId);
            psPinjam.setInt(2, barangId);

            // Menjalankan perintah INSERT peminjaman
            psPinjam.executeUpdate();

            // Menampilkan pesan sukses
            System.out.println("Data peminjaman berhasil ditambahkan.");

        } catch (Exception e) {
            // Menangani error jika terjadi kesalahan
            System.out.println("Error tambah data: " + e.getMessage());
        }
    }

    //Menampilkan data
    @Override
    public void tampil() {
        try {
            // Query SQL untuk menampilkan data peminjaman beserta user dan inventaris
            String sql =
                "SELECT p.id, u.nama, i.nama_barang, i.tersedia, p.tanggal " +
                "FROM peminjaman p " +
                "JOIN users u ON p.user_id = u.id " +
                "JOIN inventaris i ON p.inventaris_id = i.id";

            // Membuat statement untuk menjalankan query
            Statement st = conn.createStatement();

            // Menjalankan query SELECT
            ResultSet rs = st.executeQuery(sql);

            // Perulangan untuk membaca setiap baris hasil query
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("nama") + " | " +
                    rs.getString("nama_barang") + " | " +
                    rs.getString("tersedia") + " | " +
                    rs.getString("tanggal")
                );
            }

        } catch (Exception e) {
            // Menangani error saat menampilkan data
            System.out.println("Error tampil data: " + e.getMessage());
        }
    }

    //Mencari Data
    @Override
    public void cari() {
        try {
            // Meminta input kata kunci pencarian
            System.out.print("Cari nama peminjam: ");
            String keyword = sc.nextLine();

            // Query SQL dengan klausa LIKE untuk pencarian
            String sql =
                "SELECT u.nama, i.nama_barang " +
                "FROM peminjaman p " +
                "JOIN users u ON p.user_id = u.id " +
                "JOIN inventaris i ON p.inventaris_id = i.id " +
                "WHERE u.nama LIKE ?";

            // PreparedStatement untuk query dinamis
            PreparedStatement ps = conn.prepareStatement(sql);

            // Mengisi parameter pencarian
            ps.setString(1, "%" + keyword + "%");

            // Menjalankan query
            ResultSet rs = ps.executeQuery();

            // Menampilkan hasil pencarian
            while (rs.next()) {
                System.out.println(
                    rs.getString("nama") +
                    " meminjam " +
                    rs.getString("nama_barang")
                );
            }

        } catch (Exception e) {
            // Menangani error pencarian
            System.out.println("Error cari data: " + e.getMessage());
        }
    }

    // Menghapus Data
    @Override
    public void hapus() {
        try {
            // Meminta input ID peminjaman yang ingin dihapus
            System.out.print("ID peminjaman yang dihapus: ");
            int id = Integer.parseInt(sc.nextLine());

            // Query SQL untuk menghapus data berdasarkan ID
            String sql = "DELETE FROM peminjaman WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            // Mengisi parameter ID
            ps.setInt(1, id);

            // Menjalankan perintah DELETE
            ps.executeUpdate();

            // Menampilkan pesan sukses
            System.out.println("Data berhasil dihapus.");

        } catch (Exception e) {
            // Menangani error penghapusan
            System.out.println("Error hapus data: " + e.getMessage());
        }
    }
}
