package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.connectDBs;
import entity.ChiTietHoaDon;
import entity.DonVi;
import entity.GiaSanPham;
import entity.HoaDonNhap;
import entity.NhaCungCap;
import entity.SanPham;

public class DAO_HoaDonNhap {
	private static void close(ResultSet rs, PreparedStatement stmt) {
		try {
			if (rs != null) rs.close();
			if (stmt != null) stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public ArrayList<SanPham> getAllSP(){
		ArrayList<SanPham> listSP = new ArrayList<SanPham>();
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT S.maSanPham, S.tenSanPham,  D.tenDonVi, G.giaVon, G.soLuong\r\n"
					+ "FROM SanPham S\r\n"
					+ "JOIN GiaSanPham G\r\n"
					+ "ON S.maSanPham = G.maSanPham\r\n"
					+ "JOIN NhaCungCap N\r\n"
					+ "ON S.maNhaCungCap = N.maNhaCungCap\r\n"
					+ "JOIN DonVi D\r\n"
					+ "ON G.maDonVi = D.maDonVi");
			rs = stmt.executeQuery();
			while(rs.next()) {
				GiaSanPham gsp = new GiaSanPham();
				DonVi dv = new DonVi();
				
				gsp.setGiaVon(rs.getDouble("giaVon"));
				gsp.setSoLuong(rs.getInt("soLuong"));
				dv.setTenDonVi(rs.getString("tenDonVi"));
				gsp.setDonVi(dv);
				
				String maSP = rs.getString("maSanPham");
				String tenSP = rs.getString("tenSanPham");
				
				SanPham sp = new SanPham(maSP, tenSP, null, null, gsp);
				listSP.add(sp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			close(rs, stmt);
		}
		return listSP;
	}
	
	public ArrayList<SanPham> getAllSPTheoNCC(String ncc){
		ArrayList<SanPham> listSP = new ArrayList<SanPham>();
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT S.maSanPham, S.tenSanPham,  D.tenDonVi, G.giaVon, G.soLuong\r\n"
					+ "FROM SanPham S\r\n"
					+ "JOIN GiaSanPham G\r\n"
					+ "ON S.maSanPham = G.maSanPham\r\n"
					+ "JOIN NhaCungCap N\r\n"
					+ "ON S.maNhaCungCap = N.maNhaCungCap\r\n"
					+ "JOIN DonVi D\r\n"
					+ "ON G.maDonVi = D.maDonVi\r\n"
					+ "WHERE S.maNhaCungCap = ?");
			stmt.setString(1, ncc);
			rs = stmt.executeQuery();
			while(rs.next()) {
				GiaSanPham gsp = new GiaSanPham();
				DonVi dv = new DonVi();
				
				gsp.setGiaVon(rs.getDouble("giaVon"));
				gsp.setSoLuong(rs.getInt("soLuong"));
				dv.setTenDonVi(rs.getString("tenDonVi"));
				gsp.setDonVi(dv);
				
				String maSP = rs.getString("maSanPham");
				String tenSP = rs.getString("tenSanPham");
				
				SanPham sp = new SanPham(maSP, tenSP, null, null, gsp);
				listSP.add(sp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			close(rs, stmt);
		}
		return listSP;
	}
	
	public String getTenNhaCungCapByMaNCC(String maNCC) {
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String tenNhaCungCap = null;
        try {
            con = connectDBs.getConnConnection();
            if (con != null) {
                stmt = con.prepareStatement("SELECT tenNhaCungCap FROM NhaCungCap WHERE maNhaCungCap = ?");
                stmt.setString(1, maNCC);
                rs = stmt.executeQuery();
                if (rs.next()) {
                    tenNhaCungCap = rs.getString("tenNhaCungCap");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(rs, stmt);
        }
        return tenNhaCungCap;
    }
	
	public boolean addHoaDonNhap(HoaDonNhap hdn) {
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		boolean success = false;
		try {
			stmt = con.prepareStatement("INSERT INTO HoaDonNhap(maDonNhap, maNhaCungCap, ngayLap, trangThaiDonNhap, tongTien) VALUES (?,?,?,?,?)");
			stmt.setString(1, hdn.getMaHoaDonNhap());
			stmt.setString(2, hdn.getNhaCungCap().getMaNhaCungCap());
			LocalDate ngayLap = hdn.getNgayLap();
			java.sql.Date ngayLapSQL = java.sql.Date.valueOf(ngayLap);
			stmt.setDate(3, ngayLapSQL);
			stmt.setBoolean(4, hdn.isTrangThaiDonNhap());
			stmt.setDouble(5, hdn.getTongTien());
			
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
	
	public ArrayList<HoaDonNhap> getAllHoaDonNhap(){
		ArrayList<HoaDonNhap> listHDN = new ArrayList<HoaDonNhap>();
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT maDonNhap, N.tenNhaCungCap, ngayLap, trangThaiDonNhap, tongTien\r\n"
					+ "FROM HoaDonNhap H\r\n"
					+ "JOIN NhaCungCap N\r\n"
					+ "ON H.maNhaCungCap = N.maNhaCungCap");
			rs = stmt.executeQuery();
			while(rs.next()) {
				NhaCungCap ncc = new NhaCungCap();
				ncc.setTenNhaCungCap(rs.getString("tenNhaCungCap"));
				
				String maDonNhap = rs.getString("maDonNhap");
	            String tenNhaCungCap = rs.getString("tenNhaCungCap");
	            LocalDate ngayLap = rs.getDate("ngayLap").toLocalDate();
	            boolean trangThaiDonNhap = rs.getBoolean("trangThaiDonNhap");
	            double tongTien = rs.getDouble("tongTien");

	            HoaDonNhap hdn = new HoaDonNhap(maDonNhap, ncc, ngayLap, trangThaiDonNhap, tongTien);
	            listHDN.add(hdn);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			close(rs, stmt);
		}
		return listHDN;
	}
	
	public ArrayList<HoaDonNhap> getAllPhieuXacNhan(boolean daXacNhan) {
	    ArrayList<HoaDonNhap> listHDN = new ArrayList<>();
	    Connection con = connectDBs.getConnConnection();
	    PreparedStatement stmt = null;
	    ResultSet rs = null;
	    try {
	        String query = "SELECT H.maDonNhap, N.tenNhaCungCap, H.ngayLap, H.trangThaiDonNhap, H.tongTien " +
	                       "FROM HoaDonNhap H " +
	                       "JOIN NhaCungCap N ON H.maNhaCungCap = N.maNhaCungCap " +
	                       "WHERE H.trangThaiDonNhap = ?";
	        stmt = con.prepareStatement(query);
	        stmt.setBoolean(1, daXacNhan);
	        rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maDonNhap = rs.getString("maDonNhap");
	            String tenNhaCungCap = rs.getString("tenNhaCungCap");
	            LocalDate ngayLap = rs.getDate("ngayLap").toLocalDate();
	            boolean trangThaiDonNhap = rs.getBoolean("trangThaiDonNhap");
	            double tongTien = rs.getDouble("tongTien");

	            NhaCungCap ncc = new NhaCungCap();
	            ncc.setTenNhaCungCap(tenNhaCungCap);

	            HoaDonNhap hdn = new HoaDonNhap(maDonNhap, ncc, ngayLap, trangThaiDonNhap, tongTien);
	            listHDN.add(hdn);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        close(rs, stmt);
	    }
	    return listHDN;
	}
	
	public ArrayList<HoaDonNhap> getAllChuaPhieuXacNhan(boolean chuaXacNhan) {
	    ArrayList<HoaDonNhap> listHDN = new ArrayList<>();
	    Connection con = connectDBs.getConnConnection();
	    PreparedStatement stmt = null;
	    ResultSet rs = null;
	    try {
	        String query = "SELECT H.maDonNhap, N.tenNhaCungCap, H.ngayLap, H.trangThaiDonNhap, H.tongTien " +
	                       "FROM HoaDonNhap H " +
	                       "JOIN NhaCungCap N ON H.maNhaCungCap = N.maNhaCungCap " +
	                       "WHERE H.trangThaiDonNhap = ?";
	        stmt = con.prepareStatement(query);
	        stmt.setBoolean(1, chuaXacNhan);
	        rs = stmt.executeQuery();
	        while (rs.next()) {
	            String maDonNhap = rs.getString("maDonNhap");
	            String tenNhaCungCap = rs.getString("tenNhaCungCap");
	            LocalDate ngayLap = rs.getDate("ngayLap").toLocalDate();
	            boolean trangThaiDonNhap = rs.getBoolean("trangThaiDonNhap");
	            double tongTien = rs.getDouble("tongTien");

	            NhaCungCap ncc = new NhaCungCap();
	            ncc.setTenNhaCungCap(tenNhaCungCap);

	            HoaDonNhap hdn = new HoaDonNhap(maDonNhap, ncc, ngayLap, trangThaiDonNhap, tongTien);
	            listHDN.add(hdn);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        close(rs, stmt);
	    }
	    return listHDN;
	}
	
	public boolean setTrangThaiTrue(String maDonNhap) {
		Connection con = null;
        PreparedStatement stmt = null;
        int n = 0;
        
        try {
            con = connectDBs.getConnConnection();
            if (con != null) {
                stmt = con.prepareStatement("UPDATE HoaDonNhap\r\n"
                		+ "SET trangThaiDonNhap = 1\r\n"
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

	
	public ArrayList<HoaDonNhap> getHoaDonNhap(String maHoaDon){
		ArrayList<HoaDonNhap> listDN = new ArrayList<HoaDonNhap>();
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT H.maDonNhap, N.tenNhaCungCap, H.ngayLap, H.trangThaiDonNhap, H.tongTien\r\n"
					+ "FROM HoaDonNhap H\r\n"
					+ "JOIN NhaCungCap N\r\n"
					+ "ON H.maNhaCungCap = N.maNhaCungCap\r\n"
					+ "WHERE H.maDonNhap = ?");
			stmt.setString(1, maHoaDon);
			rs = stmt.executeQuery();
			while(rs.next()) {
				NhaCungCap ncc = new NhaCungCap();
				
				ncc.setTenNhaCungCap(rs.getString("tenNhaCungCap"));
				
				String maHDN = rs.getString("maDonNhap");
				LocalDate ngayLap = rs.getDate("ngayLap").toLocalDate();
				boolean trangThai = rs.getBoolean("trangThaiDonNhap");
				double tongTien = rs.getDouble("tongTien");
				
				HoaDonNhap hdn = new HoaDonNhap(maHoaDon, ncc, ngayLap, trangThai, tongTien);
				
				listDN.add(hdn);
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			close(rs, stmt);
		}
		return listDN;
	}
}
