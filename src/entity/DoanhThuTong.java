package entity;

public class DoanhThuTong {
	private int thang;
	private double tongDoanhThu;
	private int tongSoLuong;
	public DoanhThuTong(int thang, double tongDoanhThu, int tongSoLuong) {
		super();
		this.thang = thang;
		this.tongDoanhThu = tongDoanhThu;
		this.tongSoLuong = tongSoLuong;
	}
	public DoanhThuTong() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getThang() {
		return thang;
	}
	public void setThang(int thang) {
		this.thang = thang;
	}
	public double getTongDoanhThu() {
		return tongDoanhThu;
	}
	public void setTongDoanhThu(double tongDoanhThu) {
		this.tongDoanhThu = tongDoanhThu;
	}
	public int getTongSoLuong() {
		return tongSoLuong;
	}
	public void setTongSoLuong(int tongSoLuong) {
		this.tongSoLuong = tongSoLuong;
	}
	@Override
	public String toString() {
		return "DoanhThuTong [thang=" + thang + ", tongDoanhThu=" + tongDoanhThu + ", tongSoLuong=" + tongSoLuong + "]";
	}
	
}
