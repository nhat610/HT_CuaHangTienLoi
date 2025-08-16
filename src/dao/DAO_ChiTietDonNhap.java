package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.connectDBs;
import entity.ChiTietDonNhap;
import entity.DonVi;
import entity.GiaSanPham;
import entity.HoaDonNhap;
import entity.NhaCungCap;
import entity.SanPham;

public class DAO_ChiTietDonNhap {
	
	private static void close(ResultSet rs, PreparedStatement stmt) {
		try {
			if (rs != null) rs.close();
			if (stmt != null) stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public boolean addChiTietDonNhap(ChiTietDonNhap ctdn) {
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		boolean success = false;
		try {
			stmt = con.prepareStatement("INSERT INTO ChiTietDonNhap(maDonNhap, maGiaSanPham, soLuongNhap, trangThaiHangNhap, thanhTien) VALUES (?,?,?,?,?)");
			stmt.setString(1, ctdn.getHdn().getMaHoaDonNhap());
			stmt.setString(2, ctdn.getGsp().getMaGiaSanPham());
			stmt.setInt(3, ctdn.getSoLuongNhap());
			stmt.setBoolean(4, ctdn.isTrangThaiHangNhap());
			stmt.setDouble(5, ctdn.getThanhTien());
			
			int rowsAffected = stmt.executeUpdate();
			if (rowsAffected > 0) {
				success = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return success;
	}
	
	public String getMaGiaSanPham(String maSanPham, String tenDonVi) {
		Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String maGiaSanPham = null;
        try {
            con = connectDBs.getConnConnection();
            if (con != null) {
                stmt = con.prepareStatement("SELECT G.maGiaSanPham\r\n"
                		+ "FROM SanPham S\r\n"
                		+ "JOIN GiaSanPham G\r\n"
                		+ "ON S.maSanPham = G.maSanPham\r\n"
                		+ "JOIN NhaCungCap N\r\n"
                		+ "ON S.maNhaCungCap = N.maNhaCungCap\r\n"
                		+ "JOIN DonVi D\r\n"
                		+ "ON G.maDonVi = D.maDonVi\r\n"
                		+ "WHERE S.maSanPham = ? AND D.tenDonVi = ?");
                stmt.setString(1, maSanPham);
                stmt.setString(2, tenDonVi);
                rs = stmt.executeQuery();
                if (rs.next()) {
                	maGiaSanPham = rs.getString("maGiaSanPham");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(rs, stmt);
        }
        return maGiaSanPham;
	}
	

	public boolean setTrangThaiTrue(String maDonNhap) {
		Connection con = null;
        PreparedStatement stmt = null;
        int n = 0;
        
        try {
            con = connectDBs.getConnConnection();
            if (con != null) {
                stmt = con.prepareStatement("UPDATE ChiTietDonNhap\r\n"
                		+ "SET trangThaiHangNhap = 'True'\r\n"
                		+ "WHERE maDonNhap = ?");
                stmt.setString(1, maDonNhap);
                n = stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        return n > 0;
	}
	
	public boolean updateSoLuongSP(int sl, String magia) {
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		boolean success = false;
		try {
			stmt = con.prepareStatement("UPDATE GiaSanPham SET soLuong = soLuong + ? WHERE maGiaSanPham = ?");
			stmt.setInt(1, sl);
			stmt.setString(2, magia);
			int rowsAffected = stmt.executeUpdate();
			if (rowsAffected > 0) {
				success = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			close(null, stmt);
		}
		return success;
	}
	
	public ArrayList<ChiTietDonNhap> getCTDN(String maDonNhap) {
		ArrayList<ChiTietDonNhap> listCTDN = new ArrayList<>();
		Connection con = connectDBs.getConnConnection();
	    PreparedStatement stmt = null;
	    ResultSet rs = null;
	    try {
	        String query = "SELECT maGiaSanPham, soLuongNhap\r\n"
	        		+ "FROM ChiTietDonNhap\r\n"
	        		+ "WHERE maDonNhap = ?";
	        stmt = con.prepareStatement(query);
	        stmt.setString(1, maDonNhap);
	        rs = stmt.executeQuery();
	        while (rs.next()) {
	        	GiaSanPham gsp = new GiaSanPham();
	        	
	        	gsp.setMaGiaSanPham(rs.getString("maGiaSanPham"));
	            int soLuong = rs.getInt("soLuongNhap");
	            
	            ChiTietDonNhap ctdn = new ChiTietDonNhap(null, gsp, soLuong, false, 0);
	            
	            listCTDN.add(ctdn);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        close(rs, stmt);
	    }
	    return listCTDN;
	}
}

