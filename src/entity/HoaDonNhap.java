package entity;

import java.time.LocalDate;
import java.util.Objects;

public class HoaDonNhap {
	private String maHoaDonNhap;
	private NhaCungCap nhaCungCap;
	private LocalDate ngayLap;
	private boolean trangThaiDonNhap;
	private double tongTien;
	
	public HoaDonNhap() {
	}

	public HoaDonNhap(String maHoaDonNhap, NhaCungCap nhaCungCap, LocalDate ngayLap, boolean trangThaiDonNhap,
			double tongTien) {
		super();
		this.maHoaDonNhap = maHoaDonNhap;
		this.nhaCungCap = nhaCungCap;
		this.ngayLap = ngayLap;
		this.trangThaiDonNhap = trangThaiDonNhap;
		this.tongTien = tongTien;
	}

	@Override
	public String toString() {
		return "HoaDonNhap [maHoaDonNhap=" + maHoaDonNhap + ", nhaCungCap=" + nhaCungCap + ", ngayLap=" + ngayLap
				+ ", trangThaiDonNhap=" + trangThaiDonNhap + ", tongTien=" + tongTien + "]";
	}

	public String getMaHoaDonNhap() {
		return maHoaDonNhap;
	}

	public void setMaHoaDonNhap(String maHoaDonNhap) {
		this.maHoaDonNhap = maHoaDonNhap;
	}

	public NhaCungCap getNhaCungCap() {
		return nhaCungCap;
	}

	public void setNhaCungCap(NhaCungCap nhaCungCap) {
		this.nhaCungCap = nhaCungCap;
	}

	public LocalDate getNgayLap() {
		return ngayLap;
	}

	public void setNgayLap(LocalDate ngayLap) {
		this.ngayLap = ngayLap;
	}

	public boolean isTrangThaiDonNhap() {
		return trangThaiDonNhap;
	}

	public void setTrangThaiDonNhap(boolean trangThaiDonNhap) {
		this.trangThaiDonNhap = trangThaiDonNhap;
	}

	public double getTongTien() {
		return tongTien;
	}

	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maHoaDonNhap);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		HoaDonNhap other = (HoaDonNhap) obj;
		return Objects.equals(maHoaDonNhap, other.maHoaDonNhap);
	}
	
	
}
