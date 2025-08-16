package entity;

public class DoanhThuLoaiSP {
	private double TongDoanhThu;
	private int tongSL;
	private LoaiSanPham loaiSanPham;
	public DoanhThuLoaiSP(double tongDoanhThu, int tongSL, LoaiSanPham loaiSanPham) {
		super();
		TongDoanhThu = tongDoanhThu;
		this.tongSL = tongSL;
		this.loaiSanPham = loaiSanPham;
	}
	public DoanhThuLoaiSP() {
		super();
		// TODO Auto-generated constructor stub
	}
	public double getTongDoanhThu() {
		return TongDoanhThu;
	}
	public void setTongDoanhThu(double tongDoanhThu) {
		TongDoanhThu = tongDoanhThu;
	}
	public int getTongSL() {
		return tongSL;
	}
	public void setTongSL(int tongSL) {
		this.tongSL = tongSL;
	}
	public LoaiSanPham getLoaiSanPham() {
		return loaiSanPham;
	}
	public void setLoaiSanPham(LoaiSanPham loaiSanPham) {
		this.loaiSanPham = loaiSanPham;
	}
	@Override
	public String toString() {
		return "DoanhThuLoaiSP [TongDoanhThu=" + TongDoanhThu + ", tongSL=" + tongSL + ", loaiSanPham=" + loaiSanPham
				+ "]";
	}
	
}
