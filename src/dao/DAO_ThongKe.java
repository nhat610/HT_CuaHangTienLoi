package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectDB.connectDBs;
import entity.DoanhThuLoaiSP;
import entity.DoanhThuTong;
import entity.LoaiSanPham;
import entity.SanPham;
import entity.TopDoanhThuLoaiSP;
import entity.TopDoanhThuSP;

public class DAO_ThongKe {
//	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSP(){
//		ArrayList<DoanhThuLoaiSP>  listDoanhThuLoaiSP= new ArrayList<DoanhThuLoaiSP>() ;
//		DoanhThuLoaiSP dtlsp = null;
//		Connection con = connectDBs.getConnConnection();
//		PreparedStatement stmt = null;
//		ResultSet rs = null;
//		try {
//			
//			stmt = con.prepareStatement("SELECT SP.maLoaiSanPham, " +
//					"LSP.tenLoai, "+
//	                "SUM(CTHD.soLuong) AS TongSoLuong, " +
//	                "SUM(CTHD.soLuong * GS.donGia) AS TongDoanhThu " +
//	                "FROM ChiTietHoaDon CTHD " +
//	                "JOIN GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham " +
//	                "JOIN SanPham SP ON GS.maSanPham = SP.maSanPham " +
//	                "JOIN LoaiSanPham LSP on SP.maLoaiSanPham = LSP.maLoai "+
//	                "GROUP BY SP.maLoaiSanPham, LSP.tenLoai");
//			rs = stmt.executeQuery();
//			while(rs.next()) {
//				String maLoai = rs.getString("maLoaiSanPham");
//				String tenLoai = rs.getString("tenLoai");
//				LoaiSanPham lsp = new LoaiSanPham(maLoai, tenLoai);
//				int TongSL = rs.getInt("TongSoLuong");
//				double TongDoanhThu = rs.getDouble("TongDoanhThu");
//				dtlsp = new DoanhThuLoaiSP(TongDoanhThu, TongSL, lsp);
//				listDoanhThuLoaiSP.add(dtlsp);
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}finally {
//			try {
//				rs.close();
//				stmt.close();
//			} catch (SQLException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//		return listDoanhThuLoaiSP;
//	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPThang(int year, int month){
		ArrayList<DoanhThuLoaiSP>  listDoanhThuLoaiSP= new ArrayList<DoanhThuLoaiSP>() ;
		DoanhThuLoaiSP dtlsp = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			String query = "WITH TongSoLuong AS ("
		             + "    SELECT "
		             + "        maHoaDon, "
		             + "        SUM(soLuong) AS tongSoLuong "
		             + "    FROM "
		             + "        ChiTietHoaDon "
		             + "    GROUP BY "
		             + "        maHoaDon"
		             + ") "
		             + "SELECT "
		             + "    SP.maLoaiSanPham, "
		             + "    LSP.tenLoai, "
		             + "    MONTH(ngayLap) AS Thang,  "
		             + "    SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) AS TongDoanhThuLSP "
		             + "FROM "
		             + "    HoaDon HD "
		             + "JOIN "
		             + "    ChiTietHoaDon CTHD ON HD.maHoaDon = CTHD.maHoaDon "
		             + "JOIN "
		             + "    TongSoLuong TS ON HD.maHoaDon = TS.maHoaDon "
		             + "JOIN "
		             + "    GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham "
		             + "JOIN "
		             + "    SanPham SP ON GS.maSanPham = SP.maSanPham "
		             + "JOIN "
		             + "    LoaiSanPham LSP ON SP.maLoaiSanPham = LSP.maLoai "
		             + "WHERE YEAR(HD.ngayLap) = ? AND MONTH(HD.ngayLap) = ? "
		             + "GROUP BY "
		             + "    SP.maLoaiSanPham, LSP.tenLoai, MONTH(HD.ngayLap)";


			stmt = con.prepareStatement(query);
			stmt.setInt(1, year);
			stmt.setInt(2, month);
			rs = stmt.executeQuery();
			while(rs.next()) {
				String maLoai = rs.getString("maLoaiSanPham");
				String tenLoai = rs.getString("tenLoai");
				LoaiSanPham lsp = new LoaiSanPham(maLoai, tenLoai);
				double TongDoanhThu = rs.getDouble("TongDoanhThuLSP");
				dtlsp = new DoanhThuLoaiSP(TongDoanhThu, 0, lsp);
				listDoanhThuLoaiSP.add(dtlsp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listDoanhThuLoaiSP;
	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPQuy(int year, int quarter){
		ArrayList<DoanhThuLoaiSP>  listDoanhThuLoaiSP= new ArrayList<DoanhThuLoaiSP>() ;
		DoanhThuLoaiSP dtlsp = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			String query = "WITH TongSoLuong AS ("
					+ "    SELECT "
					+ "        maHoaDon, "
					+ "        SUM(soLuong) AS tongSoLuong "
					+ "    FROM "
					+ "        ChiTietHoaDon "
					+ "    GROUP BY "
					+ "        maHoaDon"
					+ ") "
					+ "SELECT "
					+ "    SP.maLoaiSanPham, "
					+ "    LSP.tenLoai, "
					+ "	   DATEPART(QUARTER, HD.ngayLap) AS Quy,"
					+ "    SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) AS TongDoanhThuLSP "
					+ "FROM "
					+ "    HoaDon HD "
					+ "JOIN "
					+ "    ChiTietHoaDon CTHD ON HD.maHoaDon = CTHD.maHoaDon "
					+ "JOIN "
					+ "    TongSoLuong TS ON HD.maHoaDon = TS.maHoaDon "
					+ "JOIN "
					+ "    GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham "
					+ "JOIN "
					+ "    SanPham SP ON GS.maSanPham = SP.maSanPham "
					+ "JOIN "
					+ "    LoaiSanPham LSP ON SP.maLoaiSanPham = LSP.maLoai "
					+ "WHERE YEAR(HD.ngayLap) = ? AND (DATEPART(QUARTER, HD.ngayLap) = ?)"
					+ "GROUP BY "
					+ "    SP.maLoaiSanPham, LSP.tenLoai, DATEPART(QUARTER, HD.ngayLap)";
			
			
			stmt = con.prepareStatement(query);
			stmt.setInt(1, year);
			stmt.setInt(2, quarter);
			rs = stmt.executeQuery();
			while(rs.next()) {
				String maLoai = rs.getString("maLoaiSanPham");
				String tenLoai = rs.getString("tenLoai");
				LoaiSanPham lsp = new LoaiSanPham(maLoai, tenLoai);
				double TongDoanhThu = rs.getDouble("TongDoanhThuLSP");
				dtlsp = new DoanhThuLoaiSP(TongDoanhThu, 0, lsp);
				listDoanhThuLoaiSP.add(dtlsp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listDoanhThuLoaiSP;
	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPNam(int year){
		ArrayList<DoanhThuLoaiSP>  listDoanhThuLoaiSP= new ArrayList<DoanhThuLoaiSP>() ;
		DoanhThuLoaiSP dtlsp = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			String query = "WITH TongSoLuong AS ("
		             + "    SELECT "
		             + "        maHoaDon, "
		             + "        SUM(soLuong) AS tongSoLuong "
		             + "    FROM "
		             + "        ChiTietHoaDon "
		             + "    GROUP BY "
		             + "        maHoaDon"
		             + ") "
		             + "SELECT "
		             + "    SP.maLoaiSanPham, "
		             + "    LSP.tenLoai, "
		             + "    SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) AS TongDoanhThuLSP "
		             + "FROM "
		             + "    HoaDon HD "
		             + "JOIN "
		             + "    ChiTietHoaDon CTHD ON HD.maHoaDon = CTHD.maHoaDon "
		             + "JOIN "
		             + "    TongSoLuong TS ON HD.maHoaDon = TS.maHoaDon "
		             + "JOIN "
		             + "    GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham "
		             + "JOIN "
		             + "    SanPham SP ON GS.maSanPham = SP.maSanPham "
		             + "JOIN "
		             + "    LoaiSanPham LSP ON SP.maLoaiSanPham = LSP.maLoai "
		             + "WHERE YEAR(HD.ngayLap) = ? "
		             + "GROUP BY "
		             + "    SP.maLoaiSanPham, LSP.tenLoai";

			stmt = con.prepareStatement(query);
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				String maLoai = rs.getString("maLoaiSanPham");
				String tenLoai = rs.getString("tenLoai");
				LoaiSanPham lsp = new LoaiSanPham(maLoai, tenLoai);
				double TongDoanhThu = rs.getDouble("TongDoanhThuLSP");
				dtlsp = new DoanhThuLoaiSP(TongDoanhThu, 0, lsp);
				listDoanhThuLoaiSP.add(dtlsp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listDoanhThuLoaiSP;
	}
	public ArrayList<TopDoanhThuSP> getTopDoanhThuSPNam(int year){
		ArrayList<TopDoanhThuSP>  listTopDoanhThuSP= new ArrayList<TopDoanhThuSP>() ;
		TopDoanhThuSP dtsp = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			String query = "WITH TongSoLuong AS ("
					+ "    SELECT "
					+ "        maHoaDon, "
					+ "        SUM(soLuong) AS tongSoLuong "
					+ "    FROM "
					+ "        ChiTietHoaDon "
					+ "    GROUP BY "
					+ "        maHoaDon"
					+ ") "
					+ "SELECT TOP 5 "
					+ "    SP.maSanPham, "
					+ "    SP.tenSanPham, "
					+ "    SUM(CTHD.soLuong) AS SoLuongBan, "
					+ "    SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) AS TongDoanhThuSP "
					+ "FROM "
					+ "    HoaDon HD "
					+ "JOIN "
					+ "    ChiTietHoaDon CTHD ON HD.maHoaDon = CTHD.maHoaDon "
					+ "JOIN "
					+ "    TongSoLuong TS ON HD.maHoaDon = TS.maHoaDon "
					+ "JOIN "
					+ "    GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham "
					+ "JOIN "
					+ "    SanPham SP ON GS.maSanPham = SP.maSanPham "
					+ "JOIN "
					+ "    LoaiSanPham LSP ON SP.maLoaiSanPham = LSP.maLoai "
					+ "WHERE YEAR(HD.ngayLap) = ? "
					+ "GROUP BY "
					+ "    SP.maSanPham, SP.tenSanPham "
					+ "ORDER BY "
					+ "	   SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) DESC;";
			
			
			stmt = con.prepareStatement(query);
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				String maSP = rs.getString("maSanPham");
				String tenSP = rs.getString("tenSanPham");
				
				double TongDoanhThu = rs.getDouble("TongDoanhThuSP");
				int slBan = rs.getInt("SoLuongBan");
				SanPham sp = new SanPham();
				sp.setMaSanPham(maSP);
				sp.setTenSanPham(tenSP);
				dtsp = new TopDoanhThuSP(sp, slBan, TongDoanhThu);
				listTopDoanhThuSP.add(dtsp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listTopDoanhThuSP;
	}
	public ArrayList<TopDoanhThuLoaiSP> getTopDoanhThuLSP(int year){
		ArrayList<TopDoanhThuLoaiSP>  listTopDoanhThuLSP= new ArrayList<TopDoanhThuLoaiSP>() ;
		TopDoanhThuLoaiSP dtlsp = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			String query = "WITH TongSoLuong AS ("
					+ "    SELECT "
					+ "        maHoaDon, "
					+ "        SUM(soLuong) AS tongSoLuong "
					+ "    FROM "
					+ "        ChiTietHoaDon "
					+ "    GROUP BY "
					+ "        maHoaDon"
					+ ") "
					+ "SELECT TOP 5 "
					+ "    SP.maLoaiSanPham, "
					+ "    LSP.tenLoai, "
					+ "    SUM(CTHD.soLuong) AS SoLuongBan, "
					+ "    SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) AS TongDoanhThuSP "
					+ "FROM "
					+ "    HoaDon HD "
					+ "JOIN "
					+ "    ChiTietHoaDon CTHD ON HD.maHoaDon = CTHD.maHoaDon "
					+ "JOIN "
					+ "    TongSoLuong TS ON HD.maHoaDon = TS.maHoaDon "
					+ "JOIN "
					+ "    GiaSanPham GS ON CTHD.maGiaSanPham = GS.maGiaSanPham "
					+ "JOIN "
					+ "    SanPham SP ON GS.maSanPham = SP.maSanPham "
					+ "JOIN "
					+ "    LoaiSanPham LSP ON SP.maLoaiSanPham = LSP.maLoai "
					+ "WHERE YEAR(HD.ngayLap) = ? "
					+ "GROUP BY "
					+ "    SP.maLoaiSanPham, LSP.tenLoai "
					+ "ORDER BY "
					+ "	   SUM(CTHD.thanhTien - ROUND(((CONVERT(FLOAT, HD.diemSuDung) / TS.tongSoLuong) * CTHD.soLuong), 0)) DESC;";
			
			
			stmt = con.prepareStatement(query);
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				String maLSP = rs.getString("maLoaiSanPham");
				String tenLSP = rs.getString("tenLoai");
				LoaiSanPham loaiSP = new LoaiSanPham(maLSP, tenLSP);
				double TongDoanhThu = rs.getDouble("TongDoanhThuSP");
				int slBan = rs.getInt("SoLuongBan");
				dtlsp = new TopDoanhThuLoaiSP(loaiSP, slBan, TongDoanhThu);
				listTopDoanhThuLSP.add(dtlsp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listTopDoanhThuLSP;
	}
	public ArrayList<DoanhThuTong> getTongDoanhThuThang(int year){
		ArrayList<DoanhThuTong>  listDoanhThuTong= new ArrayList<DoanhThuTong>() ;
		DoanhThuTong dtt = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT " +
					"MONTH(ngayLap) AS Thang, " +
					"COUNT(*) AS SoLuongDonHang, " +
					"SUM(tongTien) AS TongDoanhThu " +
					"FROM HoaDon HD " +
					"WHERE YEAR(HD.ngayLap) = ? " +
					"GROUP BY MONTH(HD.ngayLap) "+
					"ORDER BY Thang;");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				int TongSL = rs.getInt("SoLuongDonHang");
				int thang = rs.getInt("Thang");
				double TongDoanhThu = rs.getDouble("TongDoanhThu");
				dtt = new DoanhThuTong(thang, TongDoanhThu, TongSL);
				listDoanhThuTong.add(dtt);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listDoanhThuTong;
	}
	public ArrayList<DoanhThuTong> getTongDoanhThuQuy(int year){
		ArrayList<DoanhThuTong>  listDoanhThuTong= new ArrayList<DoanhThuTong>() ;
		DoanhThuTong dtt = null;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT " +
					"DATEPART(QUARTER, ngayLap) AS Quy, " +
					"COUNT(*) AS SoLuongDonHang, " +
					"SUM(tongTien) AS TongDoanhThu " +
					"FROM HoaDon HD " +
					"WHERE YEAR(HD.ngayLap) = ? " +
					"GROUP BY DATEPART(QUARTER, ngayLap) "+
					"ORDER BY Quy;");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				int TongSL = rs.getInt("SoLuongDonHang");
				int thang = rs.getInt("Quy");
				double TongDoanhThu = rs.getDouble("TongDoanhThu");
				dtt = new DoanhThuTong(thang, TongDoanhThu, TongSL);
				listDoanhThuTong.add(dtt);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listDoanhThuTong;
	}
	public ArrayList<Integer> getAllYear(){
		ArrayList<Integer>  year = new ArrayList<Integer>() ;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT DISTINCT  YEAR(ngayLap) AS nam FROM HoaDon");
			rs = stmt.executeQuery();
			while(rs.next()) {
				int numYear = rs.getInt("nam");
				year.add(numYear);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return year;
	}
	public ArrayList<Integer> getAllMonth(int year){
		ArrayList<Integer>  listMonth = new ArrayList<Integer>() ;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.prepareStatement("SELECT DISTINCT  MONTH(ngayLap) AS thang FROM HoaDon WHERE YEAR(ngayLap) = ? ORDER BY thang");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				int numMonth = rs.getInt("thang");
				listMonth.add(numMonth);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listMonth;
	}
	public ArrayList<Integer> getAllQuarter(int year){
		ArrayList<Integer>  listQuarter = new ArrayList<Integer>() ;
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		int numQuarter = -1;
		try {
			stmt = con.prepareStatement("SELECT DISTINCT   DATEPART(QUARTER, ngayLap) AS Quy FROM   HoaDon WHERE YEAR(ngayLap) = ? ORDER BY  Quy;");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				numQuarter = rs.getInt("Quy");
				listQuarter.add(numQuarter);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return listQuarter;
	}
	public int getSoLuongDonHangTrongNam(int year){
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		int TongSL = 0;
		try {
			stmt = con.prepareStatement("SELECT " +
					"COUNT(*) AS SoLuongDonHang " +
					"FROM HoaDon HD " +
					"WHERE YEAR(HD.ngayLap) = ?;");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				TongSL = rs.getInt("SoLuongDonHang");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return TongSL;
	}
	public double getTongDoanhThuNam(int year){
		Connection con = connectDBs.getConnConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		double tongTien = 0;
		try {
			stmt = con.prepareStatement("SELECT " +
					"SUM(tongTien) AS TongTien " +
					"FROM HoaDon HD " +
					"WHERE YEAR(HD.ngayLap) = ?;");
			stmt.setInt(1, year);
			rs = stmt.executeQuery();
			while(rs.next()) {
				tongTien = rs.getDouble("TongTien");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				rs.close();
				stmt.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return tongTien;
	}
}
