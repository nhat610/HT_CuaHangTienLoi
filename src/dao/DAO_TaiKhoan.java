package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import connectDB.connectDBs;
import entity.TaiKhoan;

public class DAO_TaiKhoan {

    public boolean addTaiKhoan(TaiKhoan taiKhoan) {
        Connection con = null;
        PreparedStatement stmt = null;
        boolean success = false;
        try {
            con = connectDBs.getConnConnection();
            String sql = "INSERT INTO TaiKhoan (maNhanVien, matKhau) VALUES (?, ?)";
            stmt = con.prepareStatement(sql);
            stmt.setString(1, taiKhoan.getNv().getMaNhanVien());
            stmt.setString(2, taiKhoan.getPass());
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                success = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return success;
    }

}
