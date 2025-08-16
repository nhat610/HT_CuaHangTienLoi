package entity;

public class TopDoanhThuLoaiSP {
	private LoaiSanPham loaiSP; 
	private int slBan;
	private double tongDoanhThuSP;
	public TopDoanhThuLoaiSP(LoaiSanPham loaiSP, int slBan, double tongDoanhThuSP) {
		super();
		this.loaiSP = loaiSP;
		this.slBan = slBan;
		this.tongDoanhThuSP = tongDoanhThuSP;
	}
	public TopDoanhThuLoaiSP() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LoaiSanPham getLoaiSP() {
		return loaiSP;
	}
	public void setLoaiSP(LoaiSanPham loaiSP) {
		this.loaiSP = loaiSP;
	}
	public int getSlBan() {
		return slBan;
	}
	public void setSlBan(int slBan) {
		this.slBan = slBan;
	}
	public double getTongDoanhThuSP() {
		return tongDoanhThuSP;
	}
	public void setTongDoanhThuSP(double tongDoanhThuSP) {
		this.tongDoanhThuSP = tongDoanhThuSP;
	}
	@Override
	public String toString() {
		return "TopDoanhThuLoaiSP [loaiSP=" + loaiSP + ", slBan=" + slBan + ", tongDoanhThuSP=" + tongDoanhThuSP + "]";
	}
	
}
