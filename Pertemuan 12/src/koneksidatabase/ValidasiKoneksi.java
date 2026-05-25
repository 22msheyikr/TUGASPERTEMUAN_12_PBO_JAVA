package koneksidatabase;
import java.sql.*;

public class ValidasiKoneksi {
    public static boolean cekKoneksi() {
        Connection conn = Koneksi.getConnection();
        if (conn != null) {
            System.out.println("Validasi berhasil! Database terhubung.");
            return true;
        } else {
            System.out.println("Validasi gagal! Database tidak terhubung.");
            return false;
        }
    }
}