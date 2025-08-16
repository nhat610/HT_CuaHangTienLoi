package entity;

import java.util.Objects;

public class ChiTietDonNhap {
	private HoaDonNhap hdn;
	private GiaSanPham gsp;
	private int soLuongNhap;
	private boolean trangThaiHangNhap;
	private double thanhTien;
	
	public ChiTietDonNhap() {
		super();
	}
	public ChiTietDonNhap(HoaDonNhap hdn, GiaSanPham gsp, int soLuongNhap, boolean trangThaiHangNhap,
			double thanhTien) {
		super();
		this.hdn = hdn;
		this.gsp = gsp;
		this.soLuongNhap = soLuongNhap;
		this.trangThaiHangNhap = trangThaiHangNhap;
		this.thanhTien = thanhTien;
	}
	public HoaDonNhap getHdn() {
		return hdn;
	}
	public void setHdn(HoaDonNhap hdn) {
		this.hdn = hdn;
	}
	public GiaSanPham getGsp() {
		return gsp;
	}
	public void setGsp(GiaSanPham gsp) {
		this.gsp = gsp;
	}
	public int getSoLuongNhap() {
		return soLuongNhap;
	}
	public void setSoLuongNhap(int soLuongNhap) {
		this.soLuongNhap = soLuongNhap;
	}
	public boolean isTrangThaiHangNhap() {
		return trangThaiHangNhap;
	}
	public void setTrangThaiHangNhap(boolean trangThaiHangNhap) {
		this.trangThaiHangNhap = trangThaiHangNhap;
	}
	public double getThanhTien() {
		return thanhTien;
	}
	public void setThanhTien(double thanhTien) {
		this.thanhTien = thanhTien;
	}
	
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((hdn == null) ? 0 : hdn.hashCode());
		return result;
	}
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ChiTietDonNhap other = (ChiTietDonNhap) obj;
		if (hdn == null) {
			if (other.hdn != null)
				return false;
		} else if (!hdn.equals(other.hdn))
			return false;
		return true;
	}
	public String toString() {
		return "ChiTietDonNhap [hdn=" + hdn + ", gsp=" + gsp + ", soLuongNhap=" + soLuongNhap + ", trangThaiHangNhap="
				+ trangThaiHangNhap + ", thanhTien=" + thanhTien + "]";
	}
	
	
	
}
