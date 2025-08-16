package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.connectDBs;
import entity.NhanVien;


public class DAO_NhanVien {
	private static void close(ResultSet rs, PreparedStatement stmt) {
		try {
			if (rs != null) rs.close();
			if (stmt != null) stmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
//	public ArrayList<NhanVien> getMaNhanVienHoacTen(String infoNhanVien) {
//		ArrayList<NhanVien> listNhanVien = new ArrayList<NhanVien>();
//		Connection con = connectDBs.getConnConnection();
//		PreparedStatement stmt = null;
//		ResultSet rs = null;
//		try {
//			stmt = con.prepareStatement(""
//							+"");
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
//		return null;
//		
//	}
	public ArrayList<NhanVien> getAllNhanVien() {
		ArrayList<NhanVien> listNhanVien = new ArrayList<NhanVien>();
        Connection con = connectDBs.getConnConnection();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = con.prepareStatement("SELECT * FROM NhanVien");
            rs = stmt.executeQuery();
            while (rs.next()) {
            	String maNV = rs.getString("maNhanVien");
                String hoTen = rs.getString("hoTen");
                LocalDate ngaySinh = rs.getDate("ngaySinh").toLocalDate();
                LocalDate ngayNhanViec = rs.getDate("ngayNhanViec").toLocalDate();
                boolean trangThai = rs.getBoolean("trangThai");
                String soDT = rs.getString("soDienThoai");
                String diaChi = rs.getString("diaChi");
                String chucDanh = rs.getString("chucDanh");
//                String maNhanVien, String hoTen, String diaChi, String soDienThoai, String chucDanh,
//    			LocalDate ngaySinh, LocalDate ngayNhanViec, boolean trangThai
                NhanVien nv = new NhanVien(maNV, hoTen, diaChi, soDT, chucDanh, ngaySinh, ngayNhanViec, trangThai);
                listNhanVien.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
        	 close(rs,stmt);
        }
        return listNhanVien;
    }
	
	public boolean addNhanVien(NhanVien nv) {
	    connectDBs.getInstance();
	    Connection con = connectDBs.getConnConnection();
	    PreparedStatement stmt = null;
	    int n = 0;
	    try {
	        stmt = con.prepareStatement("INSERT INTO NhanVien (maNhanVien, hoTen, ngaySinh, ngayNhanViec, trangThai, soDienThoai, diaChi, chucDanh) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
	        stmt.setString(1, nv.getMaNhanVien());
	        stmt.setString(2, nv.getHoTen());
	        stmt.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh()));
	        stmt.setDate(4, java.sql.Date.valueOf(nv.getNgayNhanViec()));
	        stmt.setBoolean(5, nv.isTrangThai());
	        stmt.setString(6, nv.getSoDienThoai());
	        stmt.setString(7, nv.getDiaChi());
	        stmt.setString(8, nv.getChucDanh());
	        
	        n = stmt.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
				stmt.close();
			} catch (SQLException e2) {
				// TODO: handle exception
				e2.printStackTrace();
			}
	    }
	    return n > 0;
	}


	
	 public boolean updateNhanVien(NhanVien nv) {
		 	connectDBs.getInstance();
		    Connection con = connectDBs.getConnConnection();
		    PreparedStatement stmt = null;
		    int n = 0;
	        try {
	            stmt = con.prepareStatement("UPDATE NhanVien SET maNhanVien=?, hoTen=?, ngaySinh=?, ngayNhanViec=?, diaChi=?, soDienThoai=?, chucDanh=? WHERE trangThai=?");
	            stmt.setString(1, nv.getMaNhanVien());
	            stmt.setString(2, nv.getHoTen());
	            stmt.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh()));
		        stmt.setDate(4, java.sql.Date.valueOf(nv.getNgayNhanViec()));
	            stmt.setString(5, nv.getDiaChi());
	            stmt.setString(6, nv.getSoDienThoai());
	            //stmt.setString(7, nv.getDiaChi());
		        stmt.setString(7, nv.getChucDanh());
		        stmt.setBoolean(8, nv.isTrangThai());
	            n = stmt.executeUpdate();
	           
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	        	try {
					stmt.close();
				} catch (SQLException e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
	        }
	        return n>0;
	    }
	 public boolean deleteNhanVien(NhanVien nv) {
	        Connection con = connectDBs.getConnConnection();
	        PreparedStatement stmt = null;
	        boolean success = false;
	        try {
	            stmt = con.prepareStatement("DELETE FROM NhanVien WHERE maNhanVien = ?");
	            stmt.setString(1, nv.getMaNhanVien());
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
	 public ArrayList<NhanVien> getNhanVienTheoMa(String ma) {
		 ArrayList<NhanVien> listNV = new ArrayList<NhanVien>();
		 Connection con = connectDBs.getConnConnection();
		 PreparedStatement stmt = null;
		 ResultSet rs = null;
		 try {
			stmt = con.prepareStatement("SELECT maNhanVien, hoTen, ngaySinh, ngayNhanViec, trangThai, soDienThoai, diaChi, chucDanh FROM NhanVien WHERE maNhanVien = ?");
			stmt.setString(1, ma);
			rs = stmt.executeQuery();
			while (rs.next()) {
            	String maNV = rs.getString("maNhanVien");
                String hoTen = rs.getString("hoTen");
                LocalDate ngaySinh = rs.getDate("ngaySinh").toLocalDate();
                LocalDate ngayNhanViec = rs.getDate("ngayNhanViec").toLocalDate();
                boolean trangThai = rs.getBoolean("trangThai");
                String soDT = rs.getString("soDienThoai");
                String diaChi = rs.getString("diaChi");
                String chucDanh = rs.getString("chucDanh");
                NhanVien nv = new NhanVien(maNV, hoTen, diaChi, soDT, chucDanh, ngaySinh, ngayNhanViec, trangThai);
                listNV.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
//        	if (rs != null) {
//				try {
//					rs.close();
//				} catch (SQLException e) {
//					// TODO: handle exception
//					e.printStackTrace();
//				}
//			}
//        	if (stmt != null) {
//				try {
//					stmt.close();
//				} catch (SQLException e) {
//					// TODO: handle exception
//					e.printStackTrace();
//				}
//			}
        	close(rs, stmt);
        }
        return listNV;
		
	}
	 public ArrayList<NhanVien> getNhanVienTheoSDT(String soDT) {
		    ArrayList<NhanVien> listNV = new ArrayList<NhanVien>();
		    Connection con = connectDBs.getConnConnection();
		    PreparedStatement stmt = null;
		    ResultSet rs = null;
		    try {
		        stmt = con.prepareStatement("SELECT maNhanVien, hoTen, ngaySinh, ngayNhanViec, trangThai, soDienThoai, diaChi, chucDanh FROM NhanVien WHERE soDienThoai = ?");
		        stmt.setString(1, soDT);
		        rs = stmt.executeQuery();
		        while (rs.next()) {
		            String maNV = rs.getString("maNhanVien");
		            String hoTen = rs.getString("hoTen");
		            LocalDate ngaySinh = rs.getDate("ngaySinh").toLocalDate();
		            LocalDate ngayNhanViec = rs.getDate("ngayNhanViec").toLocalDate();
		            boolean trangThai = rs.getBoolean("trangThai");
		            
		            String soDTResult = rs.getString("soDienThoai");
		            String diaChi = rs.getString("diaChi");
		            String chucDanh = rs.getString("chucDanh");
		            NhanVien nv = new NhanVien(maNV, hoTen, diaChi, soDTResult, chucDanh, ngaySinh, ngayNhanViec, trangThai);
		            listNV.add(nv);
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    } finally {
		        close(rs, stmt);
		    }
		    return listNV;
		}

}
