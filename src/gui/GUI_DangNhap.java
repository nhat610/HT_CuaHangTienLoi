package gui;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.border.MatteBorder;

import bus.BUS_DangNhap;
import connectDB.connectDBs;
import custom_Gui.RoundedButton;
import entity.TaiKhoan;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JButton;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.BorderLayout;
import javax.swing.SwingConstants;
import javax.swing.JTextField;

public class GUI_DangNhap extends JFrame implements ActionListener {

    ImageIcon appIcon = new ImageIcon("/image/logoLogin.PNG");
    private JButton btnClosePage;
    private JTextField txtMaNv;
    private JPasswordField txtMatKhau;
    private RoundedButton btnLogin;
    public static String maNhanVienHienTai;
    private BUS_DangNhap bus_DangNhap = new BUS_DangNhap();
    
    public GUI_DangNhap() {
        try {
            connectDBs.getInstance().connect();
            System.out.println("Connected !!!!!");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        setSize(600, 400);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setIconImage(appIcon.getImage());
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(40, 40, 40));

        JPanel pnlBody = new JPanel();
        pnlBody.setBounds(50, 40, 500, 300);
        getContentPane().add(pnlBody);
        pnlBody.setLayout(null);
        pnlBody.setBackground(new Color(255, 255, 255)); 

        JLabel lblTittle = new JLabel("ĐĂNG NHẬP HỆ THỐNG");
        lblTittle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTittle.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        lblTittle.setBounds(50, 10, 400, 30);
        pnlBody.add(lblTittle);
        
        JLabel lblMaNv = new JLabel("Tài Khoản ");
        lblMaNv.setFont(new Font("Segoe UI Semibold", Font.BOLD, 17));
        lblMaNv.setBounds(20, 50, 160, 22);
        pnlBody.add(lblMaNv);

        txtMaNv = new JTextField();
        txtMaNv.setBackground(Color.decode("#eaeaea"));
        txtMaNv.setBorder(new MatteBorder(1, 1, 2, 1, Color.decode("#e0dad9")));
        txtMaNv.setHorizontalAlignment(SwingConstants.CENTER);
        txtMaNv.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        txtMaNv.setBounds(20, 80, 455, 35);
        pnlBody.add(txtMaNv);
        txtMaNv.setColumns(10);

        JLabel lblMatKhau = new JLabel("Mật Khẩu ");
        lblMatKhau.setFont(new Font("Segoe UI Semibold", Font.BOLD, 17));
        lblMatKhau.setBounds(20, 125, 110, 22);
        pnlBody.add(lblMatKhau);

        txtMatKhau = new JPasswordField();
        txtMatKhau.setBackground(Color.decode("#eaeaea"));
        txtMatKhau.setBorder(new MatteBorder(1, 1, 2, 1, Color.decode("#e0dad9")));
        txtMatKhau.setHorizontalAlignment(SwingConstants.CENTER);
        txtMatKhau.setBounds(20, 150, 455, 35);
        txtMatKhau.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        txtMatKhau.setEchoChar('•');
        pnlBody.add(txtMatKhau);
        txtMatKhau.setColumns(10);

        btnLogin = new RoundedButton("ĐĂNG NHẬP", null, 10, 0, 2f);
        btnLogin.setBackground(new Color(100, 149, 237));
        btnLogin.setForeground(new Color(255, 255, 255));
        btnLogin.setFont(new Font("Segoe UI Semibold", Font.BOLD, 16));
        btnLogin.setBounds(20, 210, 455, 38);
        pnlBody.add(btnLogin);

        btnClosePage = new JButton("×");
        btnClosePage.setBackground(Color.decode("#B16E5C"));
        btnClosePage.setForeground(Color.decode("#ffffff"));
        btnClosePage.setFont(new Font("Tahoma", Font.BOLD, 36));
        btnClosePage.setBorder(new MatteBorder(0, 0, 0, 0, (Color) new Color(255, 255, 255)));
        btnClosePage.setBounds(550, 0, 45, 45);
        getContentPane().add(btnClosePage);

        btnClosePage.addActionListener(this);
        btnLogin.addActionListener(this);

        setVisible(true);

        txtMaNv.requestFocus();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o == btnClosePage) {
            this.dispose();
        }

        if (o == btnLogin) {
            String maNV = txtMaNv.getText();
            String pass = String.valueOf(txtMatKhau.getPassword());
            TaiKhoan tk = bus_DangNhap.getTaiKhoan(maNV);
            if (tk == null || !tk.getPass().equals(pass)) {
                JOptionPane.showMessageDialog(this, "Tài khoản hoặc mật khẩu không hợp lệ!!");
            } else {
                GUI_DangNhap.maNhanVienHienTai = maNV;
                new App_Main().setVisible(true);
                dispose();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GUI_DangNhap();
        });
    }
}
