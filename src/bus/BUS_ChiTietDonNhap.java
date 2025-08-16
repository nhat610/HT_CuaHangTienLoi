package bus;

import java.util.ArrayList;

import dao.DAO_ChiTietDonNhap;
import entity.ChiTietDonNhap;

public class BUS_ChiTietDonNhap {
	DAO_ChiTietDonNhap daoCTDN = new DAO_ChiTietDonNhap();
	
	public boolean addChiTietDonNhap(ChiTietDonNhap ctdn){
		return daoCTDN.addChiTietDonNhap(ctdn);
	}
	
	public String getMaGiaSanPham(String maSanPham, String tenDonVi){
		return daoCTDN.getMaGiaSanPham(maSanPham, tenDonVi);
	}
	
	public boolean setTrangThaiTrue(String maDonNhap) {
		return daoCTDN.setTrangThaiTrue(maDonNhap);
	}
	
	public boolean updateSoLuongSP(int sl, String magia){
		return daoCTDN.updateSoLuongSP(sl, magia);
	}
	
	public ArrayList<ChiTietDonNhap> getCTDN(String maDonNhap) {
		return daoCTDN.getCTDN(maDonNhap);
	}
}
