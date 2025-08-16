package bus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.connectDBs;
import dao.DAO_NhanVien;
import entity.NhanVien;

public class BUS_NhanVien {
    private DAO_NhanVien daoNhanVien = new DAO_NhanVien();
    
    public BUS_NhanVien() {
        
    }
    
    public ArrayList<NhanVien> getAllNhanVien() {
        return daoNhanVien.getAllNhanVien();
    }
    
    public boolean addNhanVien(NhanVien nv) {
//    	if (kiemTraMaTonTai(nv.getMaNV())) {
//			return false;
//		}
		return daoNhanVien.addNhanVien(nv);
    }
    public boolean deleteNhanVien(NhanVien nv) {
        return daoNhanVien.deleteNhanVien(nv);
    }
    public boolean updateNhanVien(NhanVien nv) {
        return daoNhanVien.updateNhanVien(nv);
    }
  
	public ArrayList<NhanVien> timKiemMa(String ma) {
		// TODO Auto-generated method stub
		return daoNhanVien.getNhanVienTheoMa(ma);
	}
	public ArrayList<NhanVien> timKiemSDT(String sdt) {
		return daoNhanVien.getNhanVienTheoSDT(sdt);
	}
//	public boolean kiemTraMaTonTai(String maNV) {
//		// TODO Auto-generated method stub
//		connectDBs.getInstance();
//		Connection con = connectDBs.getConnConnection();
//		PreparedStatement stmt = null;
//		ResultSet rs = null;
//		boolean tonTai = false;
//		
//		try {
//			 String sql = "SELECT COUNT(*) AS count FROM NhanVien WHERE maNhanVien = ?";
//		        stmt = con.prepareStatement(sql);
//		        stmt.setString(1, maNV);
//		        rs = stmt.executeQuery();
//
//		        if (rs.next()) {
//		            int count = rs.getInt("count");
//		            if (count > 0) {
//		                tonTai = true;
//		            }
//		        }
//		} catch (SQLException e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}finally {
//			try {
//			    if (rs != null) {
//	                rs.close();
//	            }
//	            if (stmt != null) {
//	                stmt.close();
//	            }
//			} catch (SQLException e) {
//				// TODO: handle exception
//				e.printStackTrace();	
//			}
//		}
//		return tonTai;
//	}

	


}
