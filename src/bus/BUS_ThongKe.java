package bus;

import java.util.ArrayList;

import dao.DAO_ThongKe;
import entity.DoanhThuLoaiSP;
import entity.DoanhThuTong;
import entity.TopDoanhThuLoaiSP;
import entity.TopDoanhThuSP;

public class BUS_ThongKe {
	DAO_ThongKe dao_ThongKe = new DAO_ThongKe();
	public ArrayList<DoanhThuTong> getTongDoanhThuThang(int year){
		return dao_ThongKe.getTongDoanhThuThang(year);
	}
	public ArrayList<DoanhThuTong> getTongDoanhThuQuy(int year){
		return dao_ThongKe.getTongDoanhThuQuy(year);
	}
	public ArrayList<TopDoanhThuSP> getTopDoanhThuSPNam(int year){
		return dao_ThongKe.getTopDoanhThuSPNam(year);
	}
	public ArrayList<TopDoanhThuLoaiSP> getTopDoanhThuLSPNam(int year){
		return dao_ThongKe.getTopDoanhThuLSP(year);
	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPNam(int year){
		return dao_ThongKe.getDoanhThuLoaiSPNam(year);
	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPThang(int year, int month){
		return dao_ThongKe.getDoanhThuLoaiSPThang(year, month);
	}
	public ArrayList<DoanhThuLoaiSP> getDoanhThuLoaiSPQuy(int year, int quarter){
		return dao_ThongKe.getDoanhThuLoaiSPQuy(year , quarter);
	}
	public ArrayList<Integer> getAllYear(){
		return dao_ThongKe.getAllYear();
	}
	public ArrayList<Integer> getAllMonth(int year){
		return dao_ThongKe.getAllMonth(year);
	}
	public ArrayList<Integer> getAllQuarter(int year){
		for (int i : dao_ThongKe.getAllQuarter(year)) {
			System.out.println("Tao "+i);
		}
		return dao_ThongKe.getAllQuarter(year);
	}
	public int getSoLuongDonHangTrongNam(int year) {
		return dao_ThongKe.getSoLuongDonHangTrongNam(year);
	}
	public double getTongDoanhThuNam(int year) {
		return dao_ThongKe.getTongDoanhThuNam(year);
	}
}
