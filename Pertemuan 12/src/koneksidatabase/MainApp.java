package koneksidatabase;
import java.sql.*;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        if (!ValidasiKoneksi.cekKoneksi()) {
            System.out.println("Program dihentikan.");
            return;
        }
        Connection conn = Koneksi.getConnection();
        Statement st = conn.createStatement();

        System.out.println("\n===== DATA MAHASISWA =====");
        ResultSet rs = st.executeQuery("SELECT * FROM mahasiswa");

        while (rs.next()) {
            System.out.println(
            "ID: " + rs.getInt("id") +
            " | NIM: " + rs.getString("nim") +
            " | Nama: " + rs.getString("nama") +
            " | Jurusan: " + rs.getString("jurusan")
            );
        }

        System.out.println("\n===== TAMBAH DATA =====");
        st.executeUpdate("INSERT INTO mahasiswa (nim, nama, jurusan) " +
        "VALUES ('004', 'Dewi Lestari', 'Teknik Elektro')");
        System.out.println("Data berhasil ditambahkan!");
        System.out.println("\n===== DATA SETELAH DITAMBAH =====");
        rs = st.executeQuery("SELECT * FROM mahasiswa");
        
        while (rs.next()) {
            System.out.println(
            "ID: " + rs.getInt("id") +
            " | NIM: " + rs.getString("nim") +
            " | Nama: " + rs.getString("nama") +
            " | Jurusan: " + rs.getString("jurusan")
            );
        }
        conn.close();
    }
}