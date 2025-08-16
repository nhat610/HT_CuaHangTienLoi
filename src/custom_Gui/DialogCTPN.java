package custom_Gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Panel;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class DialogCTPN extends JDialog{
	private JLabel lblTitleCTPN;
	private JLabel lblMa;
	private JLabel lblHienMa;
	private JLabel lblNCC;
	private JLabel lblHienNCC;
	private JScrollPane scrollTableCTSP;
	private DefaultTableModel modelTableCTSP;
	private JTable tableCTSP;
	private JLabel lblNgayLap;
	private JLabel lblHienNgayLap;
	private JLabel lblTongTien;
	private JLabel lblHienTongTien;

	public DialogCTPN() {
		// TODO Auto-generated constructor stub
		setSize(600,500);
		setLocationRelativeTo(null);
		setLayout(null);
		
		
		JPanel pnlCTPN = new JPanel();
		pnlCTPN.setBackground(new Color(255, 255, 255));
		pnlCTPN.setBounds(0, 0, 600, 150);
		add(pnlCTPN);
		pnlCTPN.setLayout(null);
		
		JPanel pnlHeader = new JPanel();
		pnlHeader.setBackground(new Color(220, 239, 218));
		pnlHeader.setBounds(0, 0, 600, 50);
		pnlCTPN.add(pnlHeader);
		
		lblTitleCTPN = new JLabel("Chi Tiết Phiếu Nhập");
		lblTitleCTPN.setForeground(new Color(0, 0, 0));
		lblTitleCTPN.setFont(new Font("Times New Roman", Font.BOLD, 25));
		pnlHeader.add(lblTitleCTPN);
		
		lblMa = new JLabel("Mã Phiếu Nhập:");
		lblMa.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblMa.setBounds(30, 60, 150, 25);
		pnlCTPN.add(lblMa);
		
		lblHienMa = new JLabel("X");
		lblHienMa.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblHienMa.setBounds(200, 60, 150, 25);
		pnlCTPN.add(lblHienMa);
		
		lblNCC = new JLabel("Nhà Cung Cấp:");
		lblNCC.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNCC.setBounds(30, 90, 150, 25);
		pnlCTPN.add(lblNCC);
		
		lblHienNCC = new JLabel("X");
		lblHienNCC.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblHienNCC.setBounds(200, 90, 150, 25);
		pnlCTPN.add(lblHienNCC);
		
		lblNgayLap = new JLabel("Ngày Lập:");
		lblNgayLap.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNgayLap.setBounds(30, 120, 150, 25);
		pnlCTPN.add(lblNgayLap);
		
		lblHienNgayLap = new JLabel("X");
		lblHienNgayLap.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblHienNgayLap.setBounds(200, 120, 150, 25);
		pnlCTPN.add(lblHienNgayLap);
		
		scrollTableCTSP = new JScrollPane();
		scrollTableCTSP.setBounds(0, 150, 590, 250);
		String[] headerCTSP = {"STT", "Mã SP","Tên SP", "ĐVT", "Số Lượng", "Đơn Giá", "Trạng Thái", "Thành Tiền"};
		modelTableCTSP = new DefaultTableModel(headerCTSP,0);
		tableCTSP = new JTable(modelTableCTSP);
		tableCTSP.setFont(new Font("Times New Roman", Font.BOLD, 14));
		scrollTableCTSP.setViewportView(tableCTSP);
		tableCTSP.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableCTSP));
		tableCTSP.getTableHeader().setPreferredSize(new Dimension(tableCTSP.getTableHeader().getWidth(), 30));
		add(scrollTableCTSP);
		
		JPanel pnlTongTien = new JPanel();
		pnlTongTien.setBackground(new Color(255, 255, 255));
		pnlTongTien.setBounds(0, 400, 600, 100);
		add(pnlTongTien);
		pnlTongTien.setLayout(null);
		
		lblTongTien = new JLabel("TỔNG TIỀN:");
		lblTongTien.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblTongTien.setBounds(30, 20, 150, 25);
		pnlTongTien.add(lblTongTien);
		
		lblHienTongTien = new JLabel("X");
		lblHienTongTien.setForeground(Color.RED);
		lblHienTongTien.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblHienTongTien.setBounds(150, 20, 150, 25);
		pnlTongTien.add(lblHienTongTien);
	}
}
