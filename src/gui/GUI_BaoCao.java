package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import bus.BUS_ThongKe;
import custom_Gui.BlankPlotChart;
import custom_Gui.Chart;
import custom_Gui.ColumnChart;
import custom_Gui.CustomTableHeaderRenderer;
import custom_Gui.GradientPanelLeftRight;
import custom_Gui.ImageScaler;
import custom_Gui.ModelChart;
import custom_Gui.ModelPieChart;
import custom_Gui.MyPieChart;
import custom_Gui.RoundedPanel;
import entity.DoanhThuLoaiSP;
import entity.DoanhThuTong;
import entity.TopDoanhThuLoaiSP;
import entity.TopDoanhThuSP;

import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.time.LocalDate;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
//
//import custom_Gui.MyPieChart;
//import javafx.embed.swing.JFXPanel;
//import javafx.scene.Scene;
//import javafx.scene.layout.StackPane;


public class GUI_BaoCao extends JPanel implements ActionListener{
	private BUS_ThongKe bus_ThongKe = new BUS_ThongKe();
	private JPanel pColumn;
	private JPanel pPie;
	private JLabel lblDoanhThuTheo;
	private JComboBox<Integer> comboBar;
	private JLabel lblBar;
	private GradientPanelLeftRight pCard1;
	private GradientPanelLeftRight pCard2;
	private GradientPanelLeftRight pCard3;
	private JPanel pWrapTongQuan;
	private JLabel lblTongQuan;
	private JLabel lblTitleCard1;
	private JLabel lblDoanhThu;
	private JLabel lblTitleCard1_2;
	private JLabel lblValueDoanhThu;
	private JLabel lblNewLabel_3;
	private JLabel lblValueQuyMoGD;
	private JLabel lblNewLabel_5;
	private JLabel lblTopDoanhThu;
	private JLabel lblValueSoLuotMua;
	private JLabel lblNewLabel_1;
	private JLabel lblFilterBar;
	private JComboBox<String> comboFilterBar;
	private JComboBox<String> comboFilterPie;
	private JComboBox<String> comboValuePie;
	private DefaultComboBoxModel<String> modelComboValuePie;
	private MyPieChart pieChart;
	private JPanel pVaPie;
	private JTable tableTopDoanhThuSP;
	private DefaultTableModel modelTableTopSP;
	private JPanel pTopDoanhThuLSP;
	private JLabel lblTopDoanhThuLSP;
	private JScrollPane scrollPane_1;
	private JTable tableTopDoanhThuLoaiSP;
	private DefaultTableModel modelTableTopLSP;

	public GUI_BaoCao() {
		setSize(913,625);
		setLayout(null);

		pPie = new JPanel();
		pPie.setBackground(new Color(255, 255, 255));
		pPie.setBounds(572, 351, 341, 274);
		add(pPie);
		pPie.setLayout(new BorderLayout(0, 0));

		pColumn = new JPanel();
		pColumn.setForeground(new Color(255, 255, 255));
		pColumn.setBackground(new Color(255, 255, 255));
		pColumn.setBounds(0, 351, 565, 274);
		add(pColumn);
		pColumn.setLayout(new BorderLayout(0, 0));

		DefaultComboBoxModel<Integer> modelComBofilter = new DefaultComboBoxModel<Integer>();
		comboBar = new JComboBox<Integer>(modelComBofilter);
		comboBar.setBounds(123, 1, 130, 22);
		for (Integer years : bus_ThongKe.getAllYear()) {
			modelComBofilter.addElement(years);
		}
		comboBar.setSelectedIndex(0);
		add(comboBar);

		lblBar = new JLabel("Năm:");
		lblBar.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
		lblBar.setBounds(10, 0, 102, 22);
		add(lblBar);

		pWrapTongQuan = new RoundedPanel(20);
		pWrapTongQuan.setBackground(new Color(255, 255, 255));
		pWrapTongQuan.setForeground(new Color(255, 255, 255));
		pWrapTongQuan.setBounds(10, 33, 893, 133);
		add(pWrapTongQuan);
		pWrapTongQuan.setLayout(null);

		pCard1 = new GradientPanelLeftRight(20, new Color(121,91,241), new Color(87,47,239));
		pCard1.setBackground(new Color(255, 255, 255));
		pCard1.setBounds(10, 30, 261, 92);
		pWrapTongQuan.add(pCard1);
		pCard1.setLayout(null);

		lblTitleCard1 = new JLabel("Số lượt mua hàng");
		lblTitleCard1.setForeground(new Color(255, 255, 255));
		lblTitleCard1.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblTitleCard1.setBounds(10, 5, 142, 20);
		pCard1.add(lblTitleCard1);

		lblValueSoLuotMua = new JLabel("100,000");
		lblValueSoLuotMua.setForeground(new Color(255, 255, 255));
		lblValueSoLuotMua.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
		lblValueSoLuotMua.setBounds(10, 30, 142, 51);
		pCard1.add(lblValueSoLuotMua);

		lblNewLabel_1 = new JLabel("Lượt");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Segoe UI Semibold", Font.BOLD, 23));
		lblNewLabel_1.setBounds(178, 31, 55, 51);
		pCard1.add(lblNewLabel_1);

		pCard2 = new GradientPanelLeftRight(20, new Color(88,117,236), new Color(49,84,240));
		pCard2.setBackground(new Color(255, 255, 255));
		pCard2.setBounds(317, 30, 261, 92);
		pWrapTongQuan.add(pCard2);
		pCard2.setLayout(null);

		lblDoanhThu = new JLabel("Doanh Thu");
		lblDoanhThu.setForeground(new Color(255, 255, 255));
		lblDoanhThu.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblDoanhThu.setBounds(10, 5, 142, 20);
		pCard2.add(lblDoanhThu);

		lblValueDoanhThu = new JLabel("100,000");
		lblValueDoanhThu.setForeground(new Color(255, 255, 255));
		lblValueDoanhThu.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
		lblValueDoanhThu.setBounds(10, 30, 142, 51);
		pCard2.add(lblValueDoanhThu);

		lblNewLabel_3 = new JLabel("VND");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Segoe UI Semibold", Font.BOLD, 23));
		lblNewLabel_3.setBounds(178, 31, 55, 51);
		pCard2.add(lblNewLabel_3);

		pCard3 = new GradientPanelLeftRight(20, new Color(244,137,85), new Color(236,108,44));
		pCard3.setBackground(new Color(255, 255, 255));
		pCard3.setBounds(622, 30, 261, 92);
		pWrapTongQuan.add(pCard3);
		pCard3.setLayout(null);

		lblTitleCard1_2 = new JLabel("Quy mô giao dịch");
		lblTitleCard1_2.setForeground(new Color(255, 255, 255));
		lblTitleCard1_2.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblTitleCard1_2.setBounds(10, 5, 142, 20);
		pCard3.add(lblTitleCard1_2);

		lblValueQuyMoGD = new JLabel("100,000");
		lblValueQuyMoGD.setForeground(new Color(255, 255, 255));
		lblValueQuyMoGD.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
		lblValueQuyMoGD.setBounds(10, 30, 142, 51);
		pCard3.add(lblValueQuyMoGD);

		lblNewLabel_5 = new JLabel("VND");
		lblNewLabel_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_5.setFont(new Font("Segoe UI Semibold", Font.BOLD, 23));
		lblNewLabel_5.setBounds(178, 31, 55, 51);
		pCard3.add(lblNewLabel_5);

		lblTongQuan = new JLabel("Tổng quan");
		lblTongQuan.setHorizontalAlignment(SwingConstants.LEFT);
		lblTongQuan.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblTongQuan.setBounds(10, 0, 91, 26);
		pWrapTongQuan.add(lblTongQuan);

		JPanel pTopDoanhThuSP = new RoundedPanel(20);
		pTopDoanhThuSP.setForeground(new Color(255, 255, 255));
		pTopDoanhThuSP.setBackground(new Color(255, 255, 255));
		pTopDoanhThuSP.setBounds(10, 177, 555, 138);
		add(pTopDoanhThuSP);
		pTopDoanhThuSP.setLayout(null);

		lblTopDoanhThu = new JLabel("Top doanh thu sản phẩm");
		lblTopDoanhThu.setHorizontalAlignment(SwingConstants.LEFT);
		lblTopDoanhThu.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblTopDoanhThu.setBounds(10, 0, 192, 20);
		pTopDoanhThuSP.add(lblTopDoanhThu);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 23, 535, 104);
		pTopDoanhThuSP.add(scrollPane);
		
		String[] header = {"Top", "Mã sản phẩm", "Tên sản phẩm", "Số lượng bán", "Doanh thu"};
		modelTableTopSP = new DefaultTableModel(header,0);
		tableTopDoanhThuSP = new JTable(modelTableTopSP);
		tableTopDoanhThuSP.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableTopDoanhThuSP));
		TableColumn topSP = tableTopDoanhThuSP.getColumnModel().getColumn(0);
		topSP.setPreferredWidth(5);
		scrollPane.setViewportView(tableTopDoanhThuSP);

		lblDoanhThuTheo = new JLabel("Doanh thu theo loại SP");
		lblDoanhThuTheo.setHorizontalAlignment(SwingConstants.CENTER);
		pPie.add(lblDoanhThuTheo, BorderLayout.NORTH);
		lblDoanhThuTheo.setFont(new Font("Segoe UI Semibold", Font.BOLD, 19));
		int year = Integer.parseInt(comboBar.getSelectedItem().toString());
		comboBar.addActionListener(this);

		lblFilterBar = new JLabel("Thống kê theo:");
		lblFilterBar.setBounds(10, 326, 88, 20);
		add(lblFilterBar);

		JLabel lblFilterPie = new JLabel("Thống kê theo:");
		lblFilterPie.setBounds(572, 326, 88, 20);
		add(lblFilterPie);

		String[] typeFilterBar = {"Tháng", "Qúy"};
		comboFilterBar = new JComboBox<>(typeFilterBar);
		comboFilterBar.setBounds(108, 325, 96, 22);
		comboFilterBar.addActionListener(this);
		showBarChart(year, comboFilterBar.getSelectedItem().toString());
		add(comboFilterBar);

		String[] typeFilterPie = {"Tháng", "Qúy", "Cả năm"};
		comboFilterPie = new JComboBox<>(typeFilterPie);
		comboFilterPie.setBounds(670, 325, 102, 22);
		comboFilterPie.setSelectedIndex(2);
		comboFilterPie.addActionListener(this);
		add(comboFilterPie);

		
		
		pVaPie = new JPanel();
		pVaPie.setBounds(801, 324, 102, 22);
		add(pVaPie);
		pVaPie.setLayout(new BorderLayout(0, 0));
		
		pTopDoanhThuLSP = new RoundedPanel(20);
		pTopDoanhThuLSP.setForeground(new Color(255, 255, 255));
		pTopDoanhThuLSP.setBackground(new Color(255, 255, 255));
		pTopDoanhThuLSP.setBounds(572, 177, 331, 138);
		add(pTopDoanhThuLSP);
		pTopDoanhThuLSP.setLayout(null);
		
		lblTopDoanhThuLSP = new JLabel("Top doanh thu loại sản phẩm");
		lblTopDoanhThuLSP.setHorizontalAlignment(SwingConstants.LEFT);
		lblTopDoanhThuLSP.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));
		lblTopDoanhThuLSP.setBounds(10, 0, 229, 20);
		pTopDoanhThuLSP.add(lblTopDoanhThuLSP);
		
		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(10, 23, 311, 105);
		pTopDoanhThuLSP.add(scrollPane_1);
		
		String[] header1 = {"Top", "Tên loại", "Số lượng bán", "Doanh thu"};
		modelTableTopLSP = new DefaultTableModel(header1,0);
		tableTopDoanhThuLoaiSP = new JTable(modelTableTopLSP);
		tableTopDoanhThuLoaiSP.getTableHeader().setDefaultRenderer(new CustomTableHeaderRenderer(tableTopDoanhThuLoaiSP));
		TableColumn topLSP = tableTopDoanhThuLoaiSP.getColumnModel().getColumn(0);
		topLSP.setPreferredWidth(5);
		
		scrollPane_1.setViewportView(tableTopDoanhThuLoaiSP);
		loadThongTinTongQuan(year);
		setComboValuePie(0);
	}
	
	public void setComboValuePie(int value) {
		String filter = comboFilterPie.getSelectedItem().toString();
		if(filter.equals("Tháng")) {
			
			int year = Integer.parseInt(comboBar.getSelectedItem().toString());
			int month = Integer.parseInt(comboValuePie.getSelectedItem().toString());
			
			ArrayList<DoanhThuLoaiSP> doanhThu = bus_ThongKe.getDoanhThuLoaiSPThang(year, value);
			createPieChart(doanhThu);
		}
		if(filter.equals("Qúy")) {
			
			int year = Integer.parseInt(comboBar.getSelectedItem().toString());
			int quarter = Integer.parseInt(comboValuePie.getSelectedItem().toString());
			ArrayList<DoanhThuLoaiSP> doanhThu = bus_ThongKe.getDoanhThuLoaiSPQuy(year, value);
			createPieChart(doanhThu);
		}
		if (filter.equals("Cả năm")) {
			
			ArrayList<DoanhThuLoaiSP> doanhThu = bus_ThongKe.getDoanhThuLoaiSPNam(Integer.parseInt(comboBar.getSelectedItem().toString()));
			createPieChart(doanhThu);
		}
	}
	public void createPieChart(ArrayList<DoanhThuLoaiSP> doanhThu) {
		pPie.removeAll();
		lblDoanhThuTheo.setText("Doanh thu theo loại sản phẩm");
		pPie.add(lblDoanhThuTheo, BorderLayout.NORTH);
		pieChart = new MyPieChart();
		pieChart.setBounds(456, 5, 1, 1);
		pieChart.clearData();
		int index =112;
		for (DoanhThuLoaiSP dt : doanhThu) {
			pieChart.addData(new ModelPieChart(dt.getLoaiSanPham().getTenLoai(), dt.getTongDoanhThu(), getColor(index++)));
		}
		pPie.add(pieChart);
		pPie.revalidate();
		pPie.repaint();
	}
	public void showBarChart(int yearNow, String type) {
		JFreeChart chart;
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		if(type.equals("Tháng")) {
			ArrayList<DoanhThuTong> listDoanhThuTong = bus_ThongKe.getTongDoanhThuThang(yearNow);
			ArrayList<String> listMonth = new ArrayList<String>();
			String[] month = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"};
			listMonth.addAll(Arrays.asList(month));
			int monthNow;
			int index = 0;
			for (int i =0 ;i<listMonth.size(); i++) {
				monthNow = listDoanhThuTong.get(index).getThang();

				if(monthNow == i+1) {
//					System.out.println(monthNow);
					dataset.setValue(listDoanhThuTong.get(index).getTongDoanhThu(), "Amount", String.valueOf(monthNow));
					if(index<listDoanhThuTong.size()-1) {
						index +=1;
					}
				}else {
//					System.out.println(listMonth.get(i));
					dataset.setValue(0, "Amount", listMonth.get(i));
				}
			} 
			chart = ChartFactory.createBarChart("Doanh thu các tháng " + yearNow, "Tháng", "Doanh thu", dataset, PlotOrientation.VERTICAL, false, true, false);
		}else {
			ArrayList<DoanhThuTong> listDoanhThuTong = bus_ThongKe.getTongDoanhThuQuy(yearNow);
			ArrayList<String> listQuarter = new ArrayList<String>();
			String[] Quarter = {"1", "2", "3", "4"};
			listQuarter.addAll(Arrays.asList(Quarter));
			int quarterNow;
			int index = 0;
			for (int i =0 ;i<listQuarter.size(); i++) {
				quarterNow = listDoanhThuTong.get(index).getThang();

				if(quarterNow == i+1) {
//					System.out.println(quarterNow);
					dataset.setValue(listDoanhThuTong.get(index).getTongDoanhThu(), "Amount", String.valueOf(quarterNow));
					if(index<listDoanhThuTong.size()-1) {
						index +=1;
					}
				}else {
					System.out.println(listQuarter.get(i));
					dataset.setValue(0, "Amount", listQuarter.get(i));
				}
			}
			chart = ChartFactory.createBarChart("Doanh thu các quý " + yearNow, "Qúy", "Doanh thu", dataset, PlotOrientation.VERTICAL, false, true, false);
		}
		
		CategoryPlot categoryPlot = chart.getCategoryPlot();
		categoryPlot.setBackgroundPaint(Color.white);
		BarRenderer renderer = (BarRenderer) categoryPlot.getRenderer();
		Color clr3 = new Color(43,161,226);
		renderer.setSeriesPaint(0, clr3);

		ChartPanel barChartPanel = new ChartPanel(chart);
		barChartPanel.setBackground(new Color(255, 255, 255));
		pColumn.removeAll();
		pColumn.add(barChartPanel, BorderLayout.CENTER);
		pColumn.revalidate();
		pColumn.repaint();

	}
	public String formatMonney(double num) {
		DecimalFormat pattern = new DecimalFormat("#,###");
		return pattern.format(num);
	}
	public static Color getColor(int index) {
		// Tính toán các giá trị R, G, B dựa vào index
		int red = (index * 50) % 256; // Giá trị Red
		int green = (index * 100) % 256; // Giá trị Green
		int blue = (index * 150) % 256; // Giá trị Blue
		// Trả về đối tượng Color với các giá trị R, G, B đã tính toán
		return new Color(red, green, blue);
	}
	public void loadTopDoanhThuSP(int year) {
		ArrayList<TopDoanhThuSP> listTopDoanhThu = bus_ThongKe.getTopDoanhThuSPNam(year);
		modelTableTopSP.setRowCount(0);
		int i =1;
		for (TopDoanhThuSP topDoanhThuSP : listTopDoanhThu) {
			String[] row = {String.valueOf(i) , topDoanhThuSP.getSp().getMaSanPham(), topDoanhThuSP.getSp().getTenSanPham(), String.valueOf(topDoanhThuSP.getSlBan()), formatMonney(topDoanhThuSP.getTongDoanhThuSP())}; 
			modelTableTopSP.addRow(row);
			i++;
		}
	}
	public void loadTopDoanhThuLSP(int year) {
		ArrayList<TopDoanhThuLoaiSP> listTopDoanhThu = bus_ThongKe.getTopDoanhThuLSPNam(year);
		modelTableTopLSP.setRowCount(0);
		int i =1;
		for (TopDoanhThuLoaiSP topDoanhThuLSP : listTopDoanhThu) {
			String[] row = {String.valueOf(i) , topDoanhThuLSP.getLoaiSP().getTenLoai(), String.valueOf(topDoanhThuLSP.getSlBan()), formatMonney(topDoanhThuLSP.getTongDoanhThuSP())}; 
			modelTableTopLSP.addRow(row);
			i++;
		}
	}
	public void loadThongTinTongQuan(int year) {
		lblValueSoLuotMua.setText(String.valueOf(bus_ThongKe.getSoLuongDonHangTrongNam(year)));
		lblValueDoanhThu.setText(formatMonney(bus_ThongKe.getTongDoanhThuNam(year)));
		lblValueQuyMoGD.setText(formatMonney(bus_ThongKe.getTongDoanhThuNam(year)/bus_ThongKe.getSoLuongDonHangTrongNam(year)));
		loadTopDoanhThuSP(year);
		loadTopDoanhThuLSP(year);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		Object obj = e.getSource();
		
		
		if(obj.equals(comboBar)) {
			int year = Integer.parseInt(comboBar.getSelectedItem().toString());
			loadThongTinTongQuan(year);
		}
		if(obj.equals(comboFilterPie)) {
			System.out.println("filterPie");
			String filter = comboFilterPie.getSelectedItem().toString();
			if(filter.equals("Tháng")) {
				pVaPie.removeAll();
				modelComboValuePie = new DefaultComboBoxModel<String>();
				comboValuePie = new JComboBox<>(modelComboValuePie);
				comboValuePie.addActionListener(this);
				pVaPie.add(comboValuePie);
				for (int month : bus_ThongKe.getAllMonth(Integer.parseInt(comboBar.getSelectedItem().toString()))) {
					modelComboValuePie.addElement(String.valueOf(month));
					System.out.println(month);
				}
				comboValuePie.setSelectedIndex(0);
				pVaPie.revalidate();
				pVaPie.repaint();
				setComboValuePie(Integer.parseInt(comboValuePie.getSelectedItem().toString()));
			}
			if(filter.equals("Qúy")) {
				pVaPie.removeAll();
				modelComboValuePie = new DefaultComboBoxModel<String>();
				comboValuePie = new JComboBox<>(modelComboValuePie);
				comboValuePie.addActionListener(this);
				pVaPie.add(comboValuePie);
				for (int quarter : bus_ThongKe.getAllQuarter(Integer.parseInt(comboBar.getSelectedItem().toString()))) {
					modelComboValuePie.addElement(String.valueOf(quarter));
					System.out.println(quarter);
				}
				comboValuePie.setSelectedIndex(0);
				pVaPie.revalidate();
				pVaPie.repaint();
				setComboValuePie(Integer.parseInt(comboValuePie.getSelectedItem().toString()));
			}
			if (filter.equals("Cả năm")) {
				pVaPie.removeAll();
				System.out.println("CA NAM");
				pVaPie.revalidate();
				pVaPie.repaint();
				setComboValuePie(Integer.parseInt(comboValuePie.getSelectedItem().toString()));
				
			}
			
		}
		if(obj.equals(comboFilterBar)) {
			System.out.println("filterBar");
			int year = Integer.parseInt(comboBar.getSelectedItem().toString());
			showBarChart(year, comboFilterBar.getSelectedItem().toString());
		}
		if(obj.equals(comboValuePie)) {
			setComboValuePie(Integer.parseInt(comboValuePie.getSelectedItem().toString()));
		}
	}
}
