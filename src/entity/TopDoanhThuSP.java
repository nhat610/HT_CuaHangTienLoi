package entity;

public class TopDoanhThuSP {
	private SanPham sp; 
	private int slBan;
	private double tongDoanhThuSP;
	public TopDoanhThuSP(SanPham sp, int slBan, double tongDoanhThuSP) {
		super();
		this.sp = sp;
		this.slBan = slBan;
		this.tongDoanhThuSP = tongDoanhThuSP;
	}
	public TopDoanhThuSP() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SanPham getSp() {
		return sp;
	}
	public void setSp(SanPham sp) {
		this.sp = sp;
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
		return "TopDoanhThuSP [sp=" + sp + ", slBan=" + slBan + ", tongDoanhThuSP=" + tongDoanhThuSP + "]";
	}
	
}
