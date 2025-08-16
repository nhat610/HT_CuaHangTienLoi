package bus;

import java.util.ArrayList;

import dao.DAO_HoaDonNhap;
import entity.HoaDonNhap;
import entity.SanPham;


public class BUS_HoaDonNhap {

	private DAO_HoaDonNhap daoHDN = new DAO_HoaDonNhap();
	
	public ArrayList<SanPham> getAllSanPham(){
		return daoHDN.getAllSP();
	}
	
	public ArrayList<SanPham> getAllSanPhamTheoNCC(String maNCC){
		return daoHDN.getAllSPTheoNCC(maNCC);
	}
	
	public String getTenNhaCungCapByMaNCC(String maNCC) {
		return daoHDN.getTenNhaCungCapByMaNCC(maNCC);
	}
	
	public boolean addHoaDonNhap(HoaDonNhap hdn) {
		return daoHDN.addHoaDonNhap(hdn);
	}
	
	public ArrayList<HoaDonNhap> getAllPhieuNhap(){
		return daoHDN.getAllHoaDonNhap();
	}
	
	public ArrayList<HoaDonNhap> getAllPhieuXacNhan(Boolean daXacNhan){
		return daoHDN.getAllPhieuXacNhan(daXacNhan);
	}
	public ArrayList<HoaDonNhap> getAllChuaPhieuXacNhan(Boolean chuaXacNhan){
		return daoHDN.getAllPhieuXacNhan(chuaXacNhan);
	}
	
	public boolean setTrangThaiTrue(String maDonNhap) {
		return daoHDN.setTrangThaiTrue(maDonNhap);
	}
	
	public ArrayList<HoaDonNhap> getHoaDonNhap(String maHoaDon){
		return daoHDN.getHoaDonNhap(maHoaDon);
	}
}
