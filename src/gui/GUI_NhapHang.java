package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import org.bouncycastle.oer.Switch;

import com.toedter.calendar.JDateChooser;

import bus.BUS_ChiTietDonNhap;
import bus.BUS_HoaDonNhap;
import bus.BUS_NhaCungCap;
import custom_Gui.CustomTableHeaderRenderer;
import custom_Gui.DialogCTPN;
import custom_Gui.RoundButton;
import entity.ChiTietDonNhap;
import entity.GiaSanPham;
import entity.HoaDon;
import entity.HoaDonNhap;
import entity.NhaCungCap;
import entity.SanPham;

public class GUI_NhapHang extends JPanel implements ActionListener, MouseListener{
	private JPanel pTim;
	private JTextField txtTimNCC;
	private JScrollPane scrollTableSP;
	private DefaultTableModel modelTableSP;
	private JTable tableSP;
	private JLabel lblSoLuong;
	private JTextField txtSoLuong;
	private RoundButton btnThem;
	private JPanel pnlPN;
	private JLabel lblMa;
	private JTextField txtMa;
	private JLabel lblNCC;
	private JTextField txtNCC;
	private JLabel lblNgayLap;
	private JTextField txtNgayLap;
	private JScrollPane scrollTableCTSP;
	private DefaultTableModel modelTableCTSP;
	private JTable tableCTSP;
	private JLabel lblTongTien;
	private JLabel lblTien;
	private RoundButton btnNhap;
	private RoundButton btnLamMoi;
	private BUS_HoaDonNhap busSP;
	private ArrayList<SanPham> listSP;
	private JPanel pTimDon;
	private JTextField txtTimDon;
	private RoundButton btnLamMoiDon;
	private JComboBox cmbLoaiDon;
	private JPanel pnlLocTheoNgay;
	private JPanel pnlLocTheoGia;
	private JPanel pnlPhieu;
	private JLabel lblDanhSach;
	private JLabel lblHienThi;
	private JScrollPane scrollTablePN;
	private DefaultTableModel modelTablePN;
	private JTable tablePN;
	private JLabel lblTuNgay;
	private JDateChooser tuNgay;
	private JLabel lblDenNgay;
	private JDateChooser denNgay;
	private JPanel pnlChucNang;
	private RoundButton btnTim;
	private RoundButton btnXacNhan;
	private RoundButton btnXemCTPN;
	private RoundButton btnLoc;
	private JLabel lblTu;
	private JLabel lblGiaTu;
	private JTextField txtGiaTu;
	private JLabel lblDen;
	private JTextField txtDen;
	private BUS_HoaDonNhap busHDN;
	private ArrayList<HoaDonNhap> listHDNCXN;
	private HoaDonNhap[] listHDNXN;
	private ArrayList<ChiTietDonNhap> listCTD;
	private ArrayList<ChiTietDonNhap> listCTDN;
	private RoundButton btnLamMoiHD;

	public GUI_NhapHang() {
		setSize(913,625);
		setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane();

        JPanel pnlPhieuNhap = new JPanel();
        pnlPhieuNhap.setLayout(null);
		
		pTim = new JPanel();
		pTim.setBorder(BorderFactory.createTitledBorder("Tìm kiếm"));
		pTim.setBounds(0, 0, 400, 80);
		pnlPhieuNhap.add(pTim);
		pTim.setLayout(null);
		
		txtTimNCC = new JTextField("Nhập mã nhà cung cấp");
		txtTimNCC.setBounds(50, 30, 230, 30);
		pTim.add(txtTimNCC);
		txtTimNCC.setColumns(10);
		
		btnLamMoi = new RoundButton("Làm Mới", 5);
		btnLamMoi.setForeground(new Color(255, 255, 255));
		btnLamMoi.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnLamMoi.setBounds(290, 30, 100, 29);
		pTim.add(btnLamMoi);
		btnLamMoi.setBackground(new Color(53, 94, 241));
		btnLamMoi.setFocusPainted(false);
		
		scrollTableSP = new JScrollPane();
		scrollTableSP.setBounds(0, 90, 400, 450);
		String[] header = {"Mã SP","Tên SP", "ĐVT", "Số Lượng", "Đơn Giá"};
		modelTableSP = new DefaultTableModel(header,0);
		tableSP = new JTable(modelTableSP);
		tableSP.setFont(new Font("Times New Roman", Font.BOLD, 14));
		scrollTableSP.setViewportView(tableSP);
		tableSP.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableSP));
		tableSP.getTableHeader().setPreferredSize(new Dimension(tableSP.getTableHeader().getWidth(), 30));
		pnlPhieuNhap.add(scrollTableSP);
		
//		busSP = new BUS_HoaDonNhap();
//		listSP = busSP.getAllSanPham();
//		
//		modelTableSP.setRowCount(0);
//		for (SanPham sp : listSP) {
//			Object[] newRow = {sp.getMaSanPham(), sp.getTenSanPham(), sp.getGiaSanPham().getDonVi().getTenDonVi(), sp.getGiaSanPham().getSoLuong(), pattern.format(sp.getGiaSanPham().getGiaVon())};
//			modelTableSP.addRow(newRow);
//		}
		
		JPanel pnlThem = new JPanel();
		pnlThem.setBounds(0, 545, 400, 80);
		pnlPhieuNhap.add(pnlThem);
		pnlThem.setLayout(null);
		
		lblSoLuong = new JLabel("Số Lượng:");
		lblSoLuong.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblSoLuong.setBounds(50, 10, 100, 29);
		pnlThem.add(lblSoLuong);
		
		txtSoLuong = new JTextField("1");
		txtSoLuong.setHorizontalAlignment(JTextField.CENTER);
		txtSoLuong.setBounds(130, 10, 50, 29);
		pnlThem.add(txtSoLuong);
		txtSoLuong.setColumns(10);
		
		btnThem = new RoundButton("Thêm", 5);
		btnThem.setForeground(new Color(255, 255, 255));
		btnThem.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnThem.setBounds(200, 10, 100, 29);
		pnlThem.add(btnThem);
		btnThem.setBackground(new Color(53, 94, 241));
		btnThem.setFocusPainted(false);
		
		pnlPN = new JPanel();
		pnlPN.setBounds(430, 0, 480, 150);
		pnlPhieuNhap.add(pnlPN);
		pnlPN.setLayout(null);
		
		lblMa = new JLabel("Mã Phiếu Nhập:");
		lblMa.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblMa.setBounds(0, 15, 150, 25);
		pnlPN.add(lblMa);
		
		txtMa = new JTextField("");
		txtMa.setEditable(false);
		txtMa.setBounds(160, 15, 300, 25);
		txtMa.setText(taoMaHoaDonNhap());
		pnlPN.add(txtMa);
		txtMa.setColumns(10);
		
		lblNCC = new JLabel("Nhà Cung Cấp:");
		lblNCC.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNCC.setBounds(0, 55, 150, 25);
		pnlPN.add(lblNCC);
		
		txtNCC = new JTextField("");
		txtNCC.setEditable(false);
		txtNCC.setBounds(160, 55, 300, 25);
		pnlPN.add(txtNCC);
		txtNCC.setColumns(10);
		
		lblNgayLap = new JLabel("Ngày Lập:");
		lblNgayLap.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNgayLap.setBounds(0, 95, 150, 25);
		pnlPN.add(lblNgayLap);
		
		txtNgayLap = new JTextField("");
		txtNgayLap.setEditable(false);
		txtNgayLap.setBounds(160, 95, 300, 25);
		pnlPN.add(txtNgayLap);
		txtNgayLap.setColumns(10);
		
		LocalDate nht = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM, yyyy", new Locale("vi", "VN"));
		txtNgayLap.setText(nht.format(formatter));
		
		String ngayThangStr = txtNgayLap.getText();
		LocalDate ngayThang = LocalDate.parse(ngayThangStr, formatter);
		
		scrollTableCTSP = new JScrollPane();
		scrollTableCTSP.setBounds(430, 165, 470, 375);
		String[] headerCTSP = {"STT", "Mã SP","Tên SP", "ĐVT", "Số Lượng", "Đơn Giá", "Thành Tiền"};
		modelTableCTSP = new DefaultTableModel(headerCTSP,0);
		tableCTSP = new JTable(modelTableCTSP);
		tableCTSP.setFont(new Font("Times New Roman", Font.BOLD, 14));
		scrollTableCTSP.setViewportView(tableCTSP);
		tableCTSP.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableCTSP));
		tableCTSP.getTableHeader().setPreferredSize(new Dimension(tableCTSP.getTableHeader().getWidth(), 30));
		pnlPhieuNhap.add(scrollTableCTSP);
		
		
		JPanel pnlNhap = new JPanel();
		pnlNhap.setBounds(430, 545, 480, 80);
		pnlPhieuNhap.add(pnlNhap);
		pnlNhap.setLayout(null);
		
		lblTongTien = new JLabel("TỔNG TIỀN:");
		lblTongTien.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblTongTien.setBounds(50, 10, 120, 29);
		pnlNhap.add(lblTongTien);
		
		lblTien = new JLabel("0");
		lblTien.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblTien.setForeground(Color.RED);
		lblTien.setBounds(170, 10, 190, 29);
		pnlNhap.add(lblTien);
		
		btnNhap = new RoundButton("Nhập Hàng", 5);
		btnNhap.setForeground(new Color(255, 255, 255));
		btnNhap.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNhap.setBounds(360, 10, 120, 29);
		pnlNhap.add(btnNhap);
		btnNhap.setBackground(new Color(53, 94, 241));
		btnNhap.setFocusPainted(false);
		
		JPanel pnlTrangThai = new JPanel();
		pnlTrangThai.setLayout(null);
		
		pTimDon = new JPanel();
		pTimDon.setBorder(BorderFactory.createTitledBorder("Tìm Kiếm"));
		pTimDon.setBounds(0, 0, 400, 70);
		pnlTrangThai.add(pTimDon);
		pTimDon.setLayout(null);
		
		txtTimDon = new JTextField("Mã đơn nhập");
		txtTimDon.setBounds(10, 25, 250, 30);
		pTimDon.add(txtTimDon);
		txtTimDon.setColumns(10);
		
		
		
		btnTim = new RoundButton("Tìm", 5);
		btnTim.setForeground(new Color(255, 255, 255));
		btnTim.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnTim.setBounds(290, 25, 80, 29);
		pTimDon.add(btnTim);
		btnTim.setBackground(new Color(53, 94, 241));
		btnTim.setFocusPainted(false);
		
		pnlChucNang = new JPanel();
		pnlChucNang.setBounds(430, 0, 500, 70);
		pnlTrangThai.add(pnlChucNang);
		pnlChucNang.setLayout(null);
		
		btnLamMoiHD = new RoundButton("Làm Mới", 5);
		btnLamMoiHD.setForeground(new Color(255, 255, 255));
		btnLamMoiHD.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnLamMoiHD.setBounds(260, 25, 100, 29);
		pnlChucNang.add(btnLamMoiHD);
		btnLamMoiHD.setBackground(new Color(53, 94, 241));
		btnLamMoiHD.setFocusPainted(false);
		
		btnXacNhan = new RoundButton("Xác Nhận", 5);
		btnXacNhan.setForeground(new Color(255, 255, 255));
		btnXacNhan.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnXacNhan.setBounds(370, 25, 100, 29);
		pnlChucNang.add(btnXacNhan);
		btnXacNhan.setBackground(new Color(53, 94, 241));
		btnXacNhan.setFocusPainted(false);

		pnlPhieu = new JPanel();
		pnlPhieu.setBounds(0, 100, 913, 515);
		pnlTrangThai.add(pnlPhieu);
		pnlPhieu.setLayout(null);
		
		lblDanhSach = new JLabel("DANH SÁCH PHIẾU NHẬP");
		lblDanhSach.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblDanhSach.setBounds(10, 0, 250, 29);
		pnlPhieu.add(lblDanhSach);
		
		cmbLoaiDon = new JComboBox<>();
		cmbLoaiDon.setBounds(780, 0, 120, 30);
		cmbLoaiDon.addItem("Chưa Xác Nhận");
		cmbLoaiDon.addItem("Xác Nhận");
		cmbLoaiDon.addItem("Tất Cả");
		pnlPhieu.add(cmbLoaiDon);
		
		scrollTablePN = new JScrollPane();
		scrollTablePN.setBounds(0, 50, 913, 440);
		String[] headerPN = {"STT","Mã Phiếu Nhập", "Nhà Cung Cấp", "Ngày Lập", "Trạng Thái", "Tổng Tiền"};
		modelTablePN = new DefaultTableModel(headerPN,0);
		tablePN = new JTable(modelTablePN);
		tablePN.setFont(new Font("Times New Roman", Font.BOLD, 14));
		scrollTablePN.setViewportView(tablePN);
		tablePN.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tablePN));
		tablePN.getTableHeader().setPreferredSize(new Dimension(tablePN.getTableHeader().getWidth(), 30));
		pnlPhieu.add(scrollTablePN);
		
		DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		DecimalFormat pattern = new DecimalFormat("#,###");
		BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
		listHDNCXN = busHDN.getAllChuaPhieuXacNhan(false);
    	modelTablePN.setRowCount(0);
		for (HoaDonNhap hdn : listHDNCXN) {
			String trangThai = "Chưa Xác Nhận";
			Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
			modelTablePN.addRow(newRow);
		}
		
		tabbedPane.addTab("Nhập Hàng", pnlPhieuNhap);
	    tabbedPane.addTab("Trạng Thái Đơn Nhập", pnlTrangThai);
	    tabbedPane.setBounds(0, 0, 913, 625);
	    add(tabbedPane);
		
		btnLamMoi.addActionListener(this);
		btnThem.addActionListener(this);
		btnNhap.addActionListener(this);
		btnXacNhan.addActionListener(this);
		btnTim.addActionListener(this);
		btnLamMoiHD.addActionListener(this);
		
		tableCTSP.addMouseListener(this);
		
		txtTimNCC.addFocusListener(new FocusListener() {
			
			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
			}
			
			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				txtTimNCC.setText("");
			}
		});
		
		txtTimNCC.addKeyListener(new KeyListener() {
			
			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub
				if(e.getKeyCode() == KeyEvent.VK_ENTER) 
					timKiemTheoMaNCC(txtTimNCC.getText());
				hienThiTenNhaCC(txtTimNCC.getText());
				
			}
		});
		
		txtSoLuong.addFocusListener(new FocusListener() {
			
			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				txtSoLuong.setText("");
			}
		});
		
		txtTimDon.addFocusListener(new FocusListener() {
			
			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				txtTimDon.setText("");
				
			}
		});
		
		cmbLoaiDon.addActionListener(new ActionListener() {
			
			private ArrayList<HoaDonNhap> listHDN;
			private ArrayList<HoaDonNhap> listHDNXN;
			private ArrayList<HoaDonNhap> listHDNCXN;

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String selectedOption = (String) cmbLoaiDon.getSelectedItem();
				BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
				DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            	DecimalFormat pattern = new DecimalFormat("#,###");
				
				switch (selectedOption) {
                case "Chưa Xác Nhận":
                	listHDNCXN = busHDN.getAllChuaPhieuXacNhan(false);
                	modelTablePN.setRowCount(0);
        			for (HoaDonNhap hdn : listHDNCXN) {
        				String trangThai = "Chưa Xác Nhận";
        				Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
        				modelTablePN.addRow(newRow);
        			}
                    break;
                case "Xác Nhận":
                	listHDNXN = busHDN.getAllPhieuXacNhan(true);
                	modelTablePN.setRowCount(0);
        			for (HoaDonNhap hdn : listHDNXN) {
        				String trangThai = "Đã Xác Nhận";
        				Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
        				modelTablePN.addRow(newRow);
        			}
                    break;
                case "Tất Cả":
                	listHDN = busHDN.getAllPhieuNhap();
                	modelTablePN.setRowCount(0);
        			for (HoaDonNhap hdn : listHDN) {
        				String trangThai = "";
        				if(hdn.isTrangThaiDonNhap() == true)
        					trangThai = "Đã Xác Nhận";
        				else
        					trangThai = "Chưa Xác Nhận";
        				Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
        				modelTablePN.addRow(newRow);
        			}
                    break;

				}
			}
		});
	}
	
	public static String taoMaHoaDonNhap() {
		LocalDateTime now = LocalDateTime.now();
		String formattedDateTime = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
		String maHoaDon = formattedDateTime + getRandomNumber(100, 999);
		return maHoaDon;
	}

	public static int getRandomNumber(int min, int max) {
		return (int) ((Math.random() * (max - min)) + min);
	}
	
	public void timKiemTheoMaNCC(String maNCC) {
	    modelTableSP.setRowCount(0);

	    BUS_HoaDonNhap hdn = new BUS_HoaDonNhap();
	    ArrayList<SanPham> resultList = hdn.getAllSanPhamTheoNCC(maNCC);
	    
	    DecimalFormat pattern = new DecimalFormat("#,###");
	    
	    if(txtTimNCC.getText().trim().isEmpty())
	    	JOptionPane.showMessageDialog(this, "Vui lòng điền nhà cung cấp");
	    else if (resultList.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Nhà cung cấp hoặc sản phẩm của nhà cung cấp không tồn tại");
	    } else {
	    	for (SanPham sp : resultList) {
				Object[] newRow = {sp.getMaSanPham(), sp.getTenSanPham(), sp.getGiaSanPham().getDonVi().getTenDonVi(), sp.getGiaSanPham().getSoLuong(), pattern.format(sp.getGiaSanPham().getGiaVon())};
				modelTableSP.addRow(newRow);
			}
	    }
	}
	
	public void hienThiTenNhaCC(String maNCC) {
	    BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
	    String tenNhaCungCap = busHDN.getTenNhaCungCapByMaNCC(maNCC);
	    if (tenNhaCungCap != null) {
	        txtNCC.setText(tenNhaCungCap);
	    }
	}
	
	private void themSanPhamVaoCTSP() {
		DecimalFormat df = new DecimalFormat("#,###");
	    // Lấy số lượng từ JTextField txtSoLuong
	    String soLuongStr = txtSoLuong.getText();
	    // Chuyển đổi số lượng sang kiểu số nguyên
	    int soLuong = Integer.parseInt(soLuongStr);
	    
	    // Lấy chỉ số hàng được chọn trong bảng sản phẩm
	    int selectedRow = tableSP.getSelectedRow();
	    
	    if (selectedRow == -1) {
	        // Nếu không có hàng nào được chọn trong bảng sản phẩm
	        JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm.");
	    } else if(soLuong <= 0) {
	    	JOptionPane.showMessageDialog(this, "Số lượng phải là số lớn hơn 0.");
	    } else {
	        // Lấy thông tin sản phẩm từ hàng được chọn
	        String maSP = (String) tableSP.getValueAt(selectedRow, 0);
	        String tenSP = (String) tableSP.getValueAt(selectedRow, 1);
	        String dvt = (String) tableSP.getValueAt(selectedRow, 2);
	        String donGiaStr = (String) tableSP.getValueAt(selectedRow, 4);
	        double donGia = Double.parseDouble(donGiaStr.replaceAll(",", ""));
	        
	        // Kiểm tra xem sản phẩm đã tồn tại trong bảng chi tiết sản phẩm chưa
	        boolean existed = false;
	        for (int i = 0; i < modelTableCTSP.getRowCount(); i++) {
	            String maCTSP = (String) modelTableCTSP.getValueAt(i, 1);
	            String dvtCTSP = (String) modelTableCTSP.getValueAt(i, 3);
	            if (maSP.equals(maCTSP) && dvt.equals(dvtCTSP)) {
	                // Nếu sản phẩm đã tồn tại, cộng dồn số lượng và cập nhật tổng tiền
	                int soLuongCu = (int) modelTableCTSP.getValueAt(i, 4);
	                String tongTienCu = (String) modelTableCTSP.getValueAt(i, 5);
	                double dTongTienCu = Double.parseDouble(tongTienCu.replaceAll(",", ""));
	                
	                
	                int soLuongMoi = soLuongCu + soLuong;
	                double tongTienMoi = soLuongMoi * donGia;
	                
	                modelTableCTSP.setValueAt(soLuongMoi, i, 4);
	                
	                modelTableCTSP.setValueAt(df.format(tongTienMoi), i, 6);
	                
	                existed = true;
	                break;
	            }
	        }
	        
	        // Nếu sản phẩm chưa tồn tại trong bảng chi tiết sản phẩm, thêm mới
	        if (!existed) {
	            double tongTien = soLuong * donGia;
	            Object[] newRow = {modelTableCTSP.getRowCount() + 1, maSP, tenSP, dvt, soLuong, df.format(donGia), df.format(tongTien)};
	            modelTableCTSP.addRow(newRow);
	        }
	        
	        // Cập nhật tổng tiền
	        double tongTienHienTai = Double.parseDouble(lblTien.getText().replace(",", ""));
	        tongTienHienTai += soLuong * donGia;
	        lblTien.setText(String.format("%,.0f", tongTienHienTai));
	        
	    }
	}
	
	public void lamMoi() {
		
		txtTimNCC.setText("Nhập mã nhà cung cấp");
		
		busSP = new BUS_HoaDonNhap();
		listSP = busSP.getAllSanPham();
		DecimalFormat pattern = new DecimalFormat("#,###");
		modelTableSP.setRowCount(0);
		for (SanPham sp : listSP) {
			Object[] newRow = {sp.getMaSanPham(), sp.getTenSanPham(), sp.getGiaSanPham().getDonVi().getTenDonVi(), sp.getGiaSanPham().getSoLuong(), pattern.format(sp.getGiaSanPham().getGiaVon())};
			modelTableSP.addRow(newRow);
		}
		
		txtSoLuong.setText("0");
		
		txtMa.setText(taoMaHoaDonNhap());
		txtNCC.setText("");
		modelTableCTSP.setRowCount(0);
		lblTien.setText("0");;
	}
	
	public boolean addHoaDonNhap() {
		NhaCungCap ncc = new NhaCungCap();
		
		String maDon = txtMa.getText();
		ncc.setMaNhaCungCap(txtTimNCC.getText());
		String ngayLapStr = txtNgayLap.getText();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM, yyyy", new Locale("vi", "VN"));
		LocalDate ngayLap = LocalDate.parse(ngayLapStr, formatter);
		boolean trangThai = false;
		String tongTienStr = lblTien.getText();
		double tongTien = Double.parseDouble(tongTienStr.replace(",", ""));
		
		HoaDonNhap hdn = new HoaDonNhap(maDon, ncc, ngayLap, trangThai, tongTien);
		
		BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
		
		return busHDN.addHoaDonNhap(hdn);
	}
	
	public void addCTDN() {
		BUS_ChiTietDonNhap busCTDN = new BUS_ChiTietDonNhap();
		
		HoaDonNhap hdn = new HoaDonNhap();
		GiaSanPham gsp = new GiaSanPham();
		
		for(int i = 0; i < modelTableCTSP.getRowCount(); i++) {
			String maSP = (String) tableCTSP.getValueAt(i, 1);
			String tenDV = (String) tableCTSP.getValueAt(i, 3);
			
			hdn.setMaHoaDonNhap(txtMa.getText());
			gsp.setMaGiaSanPham(busCTDN.getMaGiaSanPham(maSP, tenDV));
			int soLuong = (int) tableCTSP.getValueAt(i, 4);
			
			System.out.println(gsp.getMaGiaSanPham());
			
			boolean trangThai = false;
			String thanhTienStr = (String) tableCTSP.getValueAt(i, 6);
			double thanhTien = Double.parseDouble(thanhTienStr.replace(",", ""));
			
			ChiTietDonNhap ctdn = new ChiTietDonNhap(hdn, gsp, soLuong, trangThai, thanhTien);
			
			System.out.println(ctdn.getGsp().getMaGiaSanPham());
			
			busCTDN.addChiTietDonNhap(ctdn);
		}
	}

	private void refreshTablePN() {
	    BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
	    DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    DecimalFormat pattern = new DecimalFormat("#,###");

	    // Lấy danh sách tất cả các phiếu nhập sau khi cập nhật
	    ArrayList<HoaDonNhap> listHDN = busHDN.getAllPhieuNhap();
	    
	    // Xóa toàn bộ dòng trong bảng
	    modelTablePN.setRowCount(0);

	    // Thêm lại các dòng từ danh sách đã cập nhật
	    listHDNCXN = busHDN.getAllChuaPhieuXacNhan(false);
    	modelTablePN.setRowCount(0);
		for (HoaDonNhap hdn : listHDNCXN) {
			String trangThai = "Chưa Xác Nhận";
			Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
			modelTablePN.addRow(newRow);
		}
	}
	
	public void update(String maDonNhap) {
		BUS_ChiTietDonNhap busCTDN = new BUS_ChiTietDonNhap();
		listCTDN = busCTDN.getCTDN(maDonNhap);
		for(ChiTietDonNhap ctdn : listCTDN) {
			String maGia = ctdn.getGsp().getMaGiaSanPham();
			int soLuong = ctdn.getSoLuongNhap();
			busCTDN.updateSoLuongSP(soLuong, maGia);
		}
	}
	
	public void timDonNhap(String maDonNhap) {
		System.out.println("Hi");
		cmbLoaiDon.setSelectedIndex(2);
	    modelTablePN.setRowCount(0);

	    BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
	    ArrayList<HoaDonNhap> resultList = busHDN.getHoaDonNhap(maDonNhap);
	    
	    DecimalFormat pattern = new DecimalFormat("#,###");
	    DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    
	    if(txtTimDon.getText().trim().isEmpty())
	    	JOptionPane.showMessageDialog(this, "Vui lòng điền nhà cung cấp");
	    else if (resultList.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Hóa đơn không tồn tại");
	    } else {
	    	for (HoaDonNhap hdn : resultList) {
	    		String trangThai = "";
	    		if(hdn.isTrangThaiDonNhap() == true)
	    			trangThai = "Đã Xác Nhận";
	    		else
	    			trangThai = "Chưa Xác Nhận";
				Object[] newRow = { modelTablePN.getRowCount() + 1,hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(),dt.format(hdn.getNgayLap()), trangThai, pattern.format(hdn.getTongTien())};
				modelTablePN.addRow(newRow);
			}
	    }
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if(o.equals(btnLamMoi)) {
			txtTimNCC.setText("Nhập mã nhà cung cấp");
			modelTableSP.setRowCount(0);
			busSP = new BUS_HoaDonNhap();
			listSP = busSP.getAllSanPham();
			DecimalFormat pattern = new DecimalFormat("#,###");
			modelTableSP.setRowCount(0);
			for (SanPham sp : listSP) {
				Object[] newRow = {sp.getMaSanPham(), sp.getTenSanPham(), sp.getGiaSanPham().getDonVi().getTenDonVi(), sp.getGiaSanPham().getSoLuong(), pattern.format(sp.getGiaSanPham().getGiaVon())};
				modelTableSP.addRow(newRow);
			}
		}
		
		if(o.equals(btnThem)) {
			themSanPhamVaoCTSP();
		}
		
		if(o.equals(btnNhap)) {
			int selectedRow = tableCTSP.getRowCount();
		    
		    if (selectedRow == 0) {
		        // Nếu không có hàng nào được chọn trong bảng sản phẩm
		        JOptionPane.showMessageDialog(this, "Không có.");
		    } else {
		    	addHoaDonNhap();
				addCTDN();
				lamMoi();
				
				BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
				DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	        	DecimalFormat pattern = new DecimalFormat("#,###");
	        	
	        	listHDNCXN = busHDN.getAllChuaPhieuXacNhan(false);
	        	modelTablePN.setRowCount(0);
				for (HoaDonNhap hdn : listHDNCXN) {
					String trangThai = "Chưa Xác Nhận";
					Object[] newRow = { modelTablePN.getRowCount() + 1, hdn.getMaHoaDonNhap(), hdn.getNhaCungCap().getTenNhaCungCap(), hdn.getNgayLap().format(dt), trangThai, pattern.format(hdn.getTongTien())};
					modelTablePN.addRow(newRow);
				}
		    }
			
			
		}
		
		if(o.equals(btnXacNhan)) {
			
			
			BUS_HoaDonNhap busHDN = new BUS_HoaDonNhap();
			BUS_ChiTietDonNhap busCTDN = new BUS_ChiTietDonNhap();
			
			int selectedRow = tablePN.getSelectedRow();
		   
		    if (selectedRow == -1) {
		    	JOptionPane.showMessageDialog(this, "Chọn phiếu nhập");
		    	
		    } else {
		    	String maPN = (String) tablePN.getValueAt(selectedRow, 1);
		    	String trangThai = (String) tablePN.getValueAt(selectedRow, 4);
		    	
		    	
		    	if(trangThai.equals("Chưa Xác Nhận")) {
		    		busHDN.setTrangThaiTrue(maPN);
		    		busCTDN.setTrangThaiTrue(maPN);
		    		update(maPN);
		    		refreshTablePN();
		    		JOptionPane.showMessageDialog(this, "Thành công");
		    	} else {
		    		JOptionPane.showMessageDialog(this, "Chọn phiếu chưa được xác nhận");
		    	}
		    }
			
		}
		
		if(o.equals(btnTim)) {
			String ma = txtTimDon.getText();
			timDonNhap(ma);
		}
		
		if(o.equals(btnLamMoiHD)) {
			txtTimDon.setText("Mã đơn nhập");
			cmbLoaiDon.setSelectedIndex(0);
		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		int select = tableCTSP.getSelectedRow();
			BUS_ChiTietDonNhap busCTDN = new BUS_ChiTietDonNhap();
			
			String maSP = (String) tableCTSP.getValueAt(select, 1);
			String tenDV = (String) tableCTSP.getValueAt(select, 3);
			
			String maGSP = busCTDN.getMaGiaSanPham(maSP, tenDV);
			int soLuong = (int) tableCTSP.getValueAt(select, 4);
			
			System.out.println(maGSP);
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
