package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import bus.BUS_NhanVien;
import custom_Gui.CustomTableHeaderRenderer;
import custom_Gui.RoundButton;
import dao.DAO_TaiKhoan;
import entity.NhaCungCap;
import entity.NhanVien;
import entity.TaiKhoan;

public class GUI_NhanVien extends JPanel implements ActionListener,MouseListener{
	private JPanel pNV;
	private JLabel lblMa;
	private JTextField txtMa;
	private JLabel lblTen;
	private JTextField txtTen;
	private JLabel lblDC;
	private JTextField txtDC;
	private JLabel lblSDT;
	private JTextField txtSDT;
	private JLabel lblTitleNV;
	private JPanel pChucNang;
	private JLabel lblTitleChucNang;
	private RoundButton btnThem;
	private RoundButton btnSua;
	private RoundButton btnXoa;
	private RoundButton btnTaiLai;
	private JPanel pTim;
	private JLabel lblTitleTim;
	private JTextField txtTimMa;
	private JTextField txtTimSDT;
	private JScrollPane scrollTableNV;
	private DefaultTableModel modelTable;
	private JTable tableNV;
	private JLabel lblCV;
	private JTextField txtCV;
	private JLabel lblNS;
	private JDateChooser txtNS;
	private JLabel lblNLV;
	private JDateChooser txtNLV;
	private JLabel lblTT;
	private JComboBox<String> cbbTT;
	private BUS_NhanVien busNV = new BUS_NhanVien();;
	private ArrayList<NhanVien> listNV;


	public GUI_NhanVien() {
		setSize(913,625);
		setLayout(null);

		JPanel pnlNV = new JPanel();
		pnlNV.setBackground(new Color(119, 165, 187));
		pnlNV.setBorder(new LineBorder(new Color(0, 0, 0)));
		pnlNV.setBounds(0, 0, 650, 345);
		add(pnlNV);
		pnlNV.setLayout(null);

		pNV = new JPanel();
		pNV.setBackground(new Color(11, 102, 106));
		pNV.setBounds(0, 0, 650, 29);
		pnlNV.add(pNV);

		lblMa = new JLabel("Mã Nhân viên:");
		lblMa.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblMa.setBounds(30, 35, 150, 29);
		pnlNV.add(lblMa);

		txtMa = new JTextField("");
		txtMa.setText(generateCode());
		txtMa.setEnabled(false);
		txtMa.setBounds(160, 35, 400, 25);
		pnlNV.add(txtMa);
		txtMa.setColumns(10);


		lblTen = new JLabel("Tên nhân viên:");
		lblTen.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblTen.setBounds(30, 75, 150, 29);
		pnlNV.add(lblTen);

		txtTen = new JTextField();
		txtTen.setBounds(160, 75, 400, 25);
		pnlNV.add(txtTen);
		txtTen.setColumns(10);

		lblDC = new JLabel("Địa Chỉ:");
		lblDC.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblDC.setBounds(30, 115, 150, 29);
		pnlNV.add(lblDC);

		txtDC = new JTextField();
		txtDC.setBounds(160, 115, 400, 25);
		pnlNV.add(txtDC);
		txtDC.setColumns(10);

		lblSDT = new JLabel("Số Điện Thoại:");
		lblSDT.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblSDT.setBounds(30, 155, 150, 29);
		pnlNV.add(lblSDT);

		txtSDT = new JTextField();
		txtSDT.setBounds(160, 155, 400, 25);
		pnlNV.add(txtSDT);
		txtSDT.setColumns(10);

		lblCV = new JLabel("Chức vụ:");
		lblCV.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblCV.setBounds(30, 195, 150, 29);
		pnlNV.add(lblCV);

		txtCV = new JTextField();
		txtCV.setBounds(160, 195, 400, 25);
		pnlNV.add(txtCV);
		txtSDT.setColumns(10);

		lblNS = new JLabel("Ngày Sinh:");
		lblNS.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNS.setBounds(30, 235, 150, 29);
		pnlNV.add(lblNS);

		txtNS = new JDateChooser();
		txtNS.setBounds(160, 235, 400, 25);
		pnlNV.add(txtNS);
		//		txtNS.setColumns(10);

		lblNLV = new JLabel("Ngày làm việc:");
		lblNLV.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNLV.setBounds(30, 275, 150, 29);
		pnlNV.add(lblNLV);

		txtNLV = new JDateChooser();
		txtNLV.setBounds(160, 275, 400, 25);
		pnlNV.add(txtNLV);
		//		txtNLV.setColumns(10);

		lblTT = new JLabel("Trạng thái:");
		lblTT.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblTT.setBounds(30, 305, 150, 29);
		pnlNV.add(lblTT);

		String [] item = {"","Đang làm","Nghỉ làm"};
		cbbTT = new JComboBox<>(item);
		cbbTT.setBounds(160, 305, 200, 29);
		pnlNV.add(cbbTT);



		lblTitleNV = new JLabel("Thông tin nhân viên");
		lblTitleNV.setForeground(new Color(197, 224, 231));
		lblTitleNV.setFont(new Font("Times New Roman", Font.BOLD, 17));
		pNV.add(lblTitleNV);

		JPanel pnlChucNang = new JPanel();
		pnlChucNang.setBackground(new Color(119, 165, 187));
		pnlChucNang.setBorder(new LineBorder(new Color(0, 0, 0)));
		pnlChucNang.setBounds(660, 0, 253, 345);;
		add(pnlChucNang);
		pnlChucNang.setLayout(null);

		pChucNang = new JPanel();
		pChucNang.setBackground(new Color(11, 102, 106));
		pChucNang.setBounds(0, 0, 253, 29);
		pnlChucNang.add(pChucNang);

		lblTitleChucNang = new JLabel("Chức năng");
		lblTitleChucNang.setForeground(new Color(197, 224, 231));
		lblTitleChucNang.setFont(new Font("Times New Roman", Font.BOLD, 17));
		pChucNang.add(lblTitleChucNang);

		btnThem = new RoundButton("Thêm", 5);
		btnThem.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnThem.setBounds(80, 50, 100, 31);
		pnlChucNang.add(btnThem);
		btnThem.setBackground(new Color(53, 94, 241));
		btnThem.setFocusPainted(false);

		btnSua = new RoundButton("Sửa", 5);
		btnSua.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnSua.setBounds(80, 100, 100, 31);
		pnlChucNang.add(btnSua);
		btnSua.setBackground(new Color(53, 94, 241));
		btnSua.setFocusPainted(false);

		btnXoa = new RoundButton("Xóa", 5);
		btnXoa.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnXoa.setBounds(80, 150, 100, 31);
		pnlChucNang.add(btnXoa);
		btnXoa.setBackground(new Color(53, 94, 241));
		btnXoa.setFocusPainted(false);

		btnTaiLai = new RoundButton("Làm mới", 5);
		btnTaiLai.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnTaiLai.setBounds(80, 200, 100, 31);
		pnlChucNang.add(btnTaiLai);
		btnTaiLai.setBackground(new Color(53, 94, 241));
		btnTaiLai.setFocusPainted(false);

		JPanel pnlTim = new JPanel();
		pnlTim.setBackground(new Color(119, 165, 187));
		pnlTim.setBorder(new LineBorder(new Color(0, 0, 0)));
		pnlTim.setBounds(0, 355, 913, 100);
		add(pnlTim);
		pnlTim.setLayout(null);

		pTim = new JPanel();
		pTim.setBackground(new Color(11, 102, 106));
		pTim.setBounds(0, 0, 913, 29);
		pTim.setLayout(new FlowLayout(FlowLayout.LEFT));;
		pnlTim.add(pTim);

		lblTitleTim = new JLabel("Tìm kiếm nhân viên");
		lblTitleTim.setForeground(new Color(197, 224, 231));
		lblTitleTim.setFont(new Font("Times New Roman", Font.BOLD, 17));
		pTim.add(lblTitleTim);

		txtTimMa = new JTextField("Nhập mã nhân viên");
		txtTimMa.setBounds(50, 50, 250, 25);
		pnlTim.add(txtTimMa);
		txtTimMa.setColumns(10);

		txtTimSDT = new JTextField("Nhập số điện thoại");
		txtTimSDT.setBounds(350, 50, 250, 25);
		pnlTim.add(txtTimSDT);
		txtTimSDT.setColumns(10);

		scrollTableNV = new JScrollPane();
		scrollTableNV.setBounds(0, 455, 913, 175);
		String[] header = {"Mã nhân viên","Tên nhân viên", "Địa Chỉ", "Số Điện Thoại","Chức vụ","Ngày Sinh","Ngày làm việc","Trạng thái"};
		modelTable = new DefaultTableModel(header,0);
		tableNV = new JTable(modelTable);
		tableNV.setFont(new Font("Times New Roman", Font.BOLD, 14));
		scrollTableNV.setViewportView(tableNV);
		tableNV.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableNV));
		tableNV.getTableHeader().setPreferredSize(new Dimension(tableNV.getTableHeader().getWidth(), 30));
		add(scrollTableNV);
		listNV = busNV.getAllNhanVien();
		modelTable.setRowCount(0);
		for (NhanVien nv : listNV) {
			String get = "";
			if (nv.isTrangThai() == true) {
				get = "Đang làm";
			}else {
				get = "Nghỉ làm";
			}
			Object[] newRow = {nv.getMaNhanVien(),nv.getHoTen(),nv.getDiaChi(),nv.getSoDienThoai(),nv.getChucDanh(),nv.getNgaySinh(),nv.getNgayNhanViec(),get};
			modelTable.addRow(newRow);
		}
		btnThem.addActionListener(this);
		btnSua.addActionListener(this);
		btnXoa.addActionListener(this);
		btnTaiLai.addActionListener(this);
		tableNV.addMouseListener(this);
		txtTimMa.addFocusListener(new FocusListener() {

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				if(txtTimMa.getText().equals(""))
					txtTimMa.setText("Nhập mã nhân viên");
			}

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				if(txtTimMa.getText().equals("Nhập mã nhân viên"))
					txtTimMa.setText("");
			}
		});
		txtTimSDT.addFocusListener(new FocusListener() {

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				if(txtTimSDT.getText().equals(""))
					txtTimSDT.setText("Nhập số điện thoại");
			}

			@Override
			public void focusGained(FocusEvent e) {
				// TODO Auto-generated method stub
				if(txtTimSDT.getText().equals("Nhập số điện thoại"))
					txtTimSDT.setText("");
			}
		});
		txtTimMa.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
				if(e.getKeyCode() == KeyEvent.VK_ENTER)
					timKiemTheoMa(txtTimMa.getText());
			}

			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub

			}
		});
	}


	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub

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

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnTaiLai)) {
			lamMoiThongTin();
			modelTable.setRowCount(0);
			busNV = new BUS_NhanVien();
			listNV = busNV.getAllNhanVien();
			for (NhanVien nv : listNV) {
				Object[] newRow = {nv.getMaNhanVien(),nv.getHoTen(),nv.getDiaChi(),nv.getSoDienThoai(),nv.getChucDanh(),nv.getNgaySinh(),nv.getNgayNhanViec(),nv.isTrangThai()};
				modelTable.addRow(newRow);
			}
		}
		if (o.equals(btnThem)) {
			String ma = txtMa.getText();
			String ten = txtTen.getText();
			//			LocalDate ns = txtNS.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			Date ns = txtNS.getDate();
			//			LocalDate nlv = txtNLV.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			Date nlv = txtNLV.getDate();
			String sdt = txtSDT.getText();
			String ttString = (String) cbbTT.getSelectedItem();
			Boolean tt;
			if (ttString.equals("Đang làm")) {
				tt = true;
			} else {
				tt = false; 
			}
			String dc = txtDC.getText();
			String cd = txtCV.getText();
			if(kiemTraRong(ma)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền mã nhân viên.");
				txtMa.requestFocus();
				return;
			}
			if(kiemTraRong(ten)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền tên nhân viên.");
				txtMa.requestFocus();
				return;
			}
			if(kiemTraRong(dc)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền địa chỉ nhân viên.");
				txtMa.requestFocus();
				return;
			}
			if(kiemTraRong(sdt)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền số điện thoại nhân viên.");
				txtMa.requestFocus();
				return;
			}
			if(kiemTraRong(cd)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền chức danh.");
				txtCV.requestFocus();
				return;
			}
			if(!kiemTraNgayRong(ns)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền ngày sinh.");
				txtNS.requestFocus();
				return;
			}
			if(!kiemTraNgayRong(nlv)) {
				JOptionPane.showMessageDialog(this, "Vui lòng điền ngày làm việc.");
				txtNS.requestFocus();
				return;
			}
			if(!kiemTraTenVaDiaChivaChucVu(ten)) {
				JOptionPane.showMessageDialog(this, "Tên không hợp lệ.");
				txtTen.requestFocus();
				return;
			}

			if(!kiemTraMa(ma)) {
				JOptionPane.showMessageDialog(this, "Mã không hợp lệ.");
				txtMa.requestFocus();
				return;
			}

			if(!kiemTraTenVaDiaChivaChucVu(dc)) {
				JOptionPane.showMessageDialog(this, "Địa chỉ không hợp lệ.");
				txtDC.requestFocus();
				return;
			}

			if (!kiemTraSDT(sdt)) {
				JOptionPane.showMessageDialog(this, "Số điện thoại không hợp lệ.");
				txtSDT.requestFocus();
				return;
			}

			if(!kiemTraTenVaDiaChivaChucVu(cd)) {
				JOptionPane.showMessageDialog(this, "Chức danh không hợp lệ.");
				txtCV.requestFocus();
				return;
			}
			if(!kiemTraNgaySinh(ns)) {
				JOptionPane.showMessageDialog(this, "Ngày sinh không trùng với ngày hiện tại.");
				txtCV.requestFocus();
				return;
			}
			if(!kiemTraDuTuoi(nlv)) {
				JOptionPane.showMessageDialog(this, "Chưa đủ 18 tuổi");
				txtCV.requestFocus();
				return;
			}
			if (cbbTT.getSelectedIndex() != -1) {

				cbbTT.setSelectedIndex(0);
			} else {
				System.out.println("Không có mục nào được chọn trong trạng thái.");
			}
			String matKhau = "12345";
			NhanVien nvx = new NhanVien();
			nvx.setMaNhanVien(ma);
			TaiKhoan tk = new TaiKhoan(nvx, matKhau);
			DAO_TaiKhoan daoTaiKhoan = new DAO_TaiKhoan();
			try {
				if (!daoTaiKhoan.addTaiKhoan(tk)) {
					JOptionPane.showMessageDialog(this, "Thêm tài khoản thất bại.");
				}
			} catch (Exception e3) {
				JOptionPane.showMessageDialog(this, "Lỗi khi thêm tài khoản: " + e3.getMessage());
			}
			LocalDate ngaySinh = ns.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate nlv1 = nlv.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			NhanVien nv = new NhanVien(ma,ten,dc,sdt,cd,ngaySinh,nlv1,tt);
			try {
				if (!busNV.addNhanVien(nv)) {
					JOptionPane.showMessageDialog(this, "Thêm nhân viên thất bại");

				}else {
					modelTable.addRow(new Object [] {nv.getMaNhanVien(),nv.getHoTen(),nv.getDiaChi(),nv.getSoDienThoai(),nv.getChucDanh(),nv.getNgaySinh(),nv.getNgayNhanViec(),nv.isTrangThai()});
				}
			} catch (Exception e2) {
				JOptionPane.showMessageDialog(this, "Trùng mã nhân viên");
			}
		}
		if (o.equals(btnSua)) {
			String ma = txtMa.getText();
			String ten = txtTen.getText();
			LocalDate ns = txtNS.getDate() != null ? txtNS.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null;
			LocalDate nlv = txtNLV.getDate() != null ? txtNLV.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null;
			String sdt = txtSDT.getText();
			String ttString = (String) cbbTT.getSelectedItem();
			Boolean tt;
			if (ttString.equals("Đang làm")) {
				tt = true;
			} else {
				tt = false; 
			}
			String dc = txtDC.getText();
			String cd = txtCV.getText();
			NhanVien nv = new NhanVien(ma,ten,dc,sdt,cd,ns,nlv,tt);
			try {
				if (!busNV.updateNhanVien(nv)) {
					JOptionPane.showMessageDialog(this, "Không thể cập nhật nhân viên");
				}else {
					int rowIndex = tableNV.getSelectedRow();
					if (rowIndex != -1) {
						modelTable.setValueAt(nv.getMaNhanVien(), rowIndex, 0);
						modelTable.setValueAt(nv.getHoTen(), rowIndex, 1);
						modelTable.setValueAt(nv.getDiaChi(), rowIndex, 2);
						modelTable.setValueAt(nv.getSoDienThoai(), rowIndex, 3);
						modelTable.setValueAt(nv.getChucDanh(), rowIndex, 4);
						modelTable.setValueAt(nv.getNgaySinh(), rowIndex, 5);
						modelTable.setValueAt(nv.getNgayNhanViec(), rowIndex, 6);
						modelTable.setValueAt(nv.isTrangThai(), rowIndex, 7);
					}
					JOptionPane.showMessageDialog(this, "Đã cập nhật nhân viên");
				}
			} catch (Exception e2) {
				// TODO: handle exception
				JOptionPane.showMessageDialog(this, "Có lỗi xảy ra khi cập nhật nhân viên");
			}
		}
		if (o.equals(btnXoa)) {
			int rowIndex = tableNV.getSelectedRow();
			if (rowIndex != -1) {
				String maNV = (String) modelTable.getValueAt(rowIndex, 0);
				NhanVien nv = new NhanVien();
				try {
					if (busNV.deleteNhanVien(nv)) {
						modelTable.removeRow(rowIndex);
						lamMoiThongTin();
						JOptionPane.showMessageDialog(this, "Đã xóa nhân viên");
					}else {
						JOptionPane.showMessageDialog(this, "Không thể xóa nhân viên");
					}
				} catch (Exception e2) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(this, "Có lỗi xảy ra khi xóa nhân viên");
				}
			}else {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên để xóa");
			}
		}
	}
	public String generateCode() {
		String newCode;
		do {
			String codePrefix = "NV";
			Random random = new Random();
			int randomNumber = random.nextInt(10000); // Sinh số ngẫu nhiên từ 0 đến 9999
			String codeSuffix = String.format("%04d", randomNumber); // Đảm bảo có đúng 4 chữ số
			newCode = codePrefix + codeSuffix;
		} while (checkCode(newCode));

		return newCode;
	}
	public boolean checkCode(String newCode) {
		ArrayList<NhanVien> listNV = busNV.getAllNhanVien();
		for (NhanVien nv : listNV) {
			if(nv.getMaNhanVien().equals(newCode)) {
				return true;
			}
		}
		return false;
	}
	public void lamMoiThongTin() {

		txtMa.setText(generateCode());
		txtTen.setText("");
		txtDC.setText("");
		txtSDT.setText("");
		txtCV.setText("");
		txtNS.setDate(null);
		txtNLV.setDate(null);
		cbbTT.setSelectedIndex(0);
	}
	public void timKiemTheoMa(String ma) {
		modelTable.setRowCount(0);
		ArrayList<NhanVien> resultList = busNV.timKiemMa(ma);
		if (resultList.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên với mã này.");
		}else {
			for (NhanVien nv : resultList) {
				Object[] newRow = {nv.getMaNhanVien(),nv.getHoTen(),nv.getDiaChi(),nv.getSoDienThoai(),nv.getChucDanh(),nv.getNgaySinh(),nv.getNgayNhanViec(),nv.isTrangThai()};
				modelTable.addRow(newRow);
			}
		}
	}
	public void timKiemTheoSDT(String sdt) {
		modelTable.setRowCount(0);
		ArrayList<NhanVien> resultList = busNV.timKiemSDT(sdt);
		if (resultList.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Không tìm thấy nhân viên với số điện thoại này.");
		}else {
			for (NhanVien nv : resultList) {
				Object[] newRow = {nv.getMaNhanVien(),nv.getHoTen(),nv.getDiaChi(),nv.getSoDienThoai(),nv.getChucDanh(),nv.getNgaySinh(),nv.getNgayNhanViec(),nv.isTrangThai()};
				modelTable.addRow(newRow);
			}
		}
	}
	private boolean kiemTraRong(String str) {
		return str == null || str.trim().isEmpty();
	}
	private boolean kiemTraNgayRong(Date date) {
		if(date == null) {
			return false;
		}
		return true;
	}
	private boolean kiemTraMa(String ma) {
		return ma.matches("NV[0-9]+");
	}
	private boolean kiemTraSDT(String sdt) {
		return sdt.matches("\\d{10}");
	}
	private boolean kiemTraTenVaDiaChivaChucVu(String tenVsDiaChi) {
		return tenVsDiaChi.matches("^[a-zA-ZÀ-ỹ0-9\\s,.-]{2,100}$");
	}
	private boolean kiemTraNgaySinh(Date ngaySinh) {
		if (ngaySinh == null) {
			return false; 
		}	    
		LocalDate ngayHienTai = LocalDate.now();
		LocalDate ns = ngaySinh.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		return ns.isBefore(ngayHienTai);
	}

	private boolean kiemTraDuTuoi(Date ngaySinh) {
		if (ngaySinh == null) {
			return false; 
		}	    
		LocalDate ngayHienTai = LocalDate.now();
		LocalDate ngayDuTuoi = ngayHienTai.minusYears(18); 
		LocalDate ns = ngaySinh.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		return  !ns.isBefore(ngayDuTuoi);
	}



}