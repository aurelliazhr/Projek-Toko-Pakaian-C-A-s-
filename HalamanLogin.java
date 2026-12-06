package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanLogin extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkIngatSaya;
    private JButton btnMasuk;
    private JButton btnKeDaftar;

    // Tombol navigasi yang dikunci sebelum user berhasil menekan "Masuk"
    private JButton btnNavUtama;
    private JButton btnNavCheckout;
    private JButton btnNavStok;
    private JButton btnNavOwner;

    public HalamanLogin() {
        DataStore.currentUser = null; // Reset status login saat membuka halaman login

        setTitle("C&A's - Halaman Login");
        setSize(960, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new BorderLayout());

        // --- TOP BAR (Terkunci sebelum login berhasil) ---
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        topBar.setOpaque(false);

        btnNavUtama = DataStore.createOutlineButton("Halaman Utama (Terkunci)");
        btnNavCheckout = DataStore.createOutlineButton("Checkout (Terkunci)");
        btnNavStok = DataStore.createOutlineButton("Stok Barang (Terkunci)");
        btnNavOwner = DataStore.createOutlineButton("Owner (Terkunci)");

        // Semua button halaman lain dinonaktifkan sampai user berhasil login
        btnNavUtama.setEnabled(false);
        btnNavCheckout.setEnabled(false);
        btnNavStok.setEnabled(false);
        btnNavOwner.setEnabled(false);

        topBar.add(btnNavUtama);
        topBar.add(btnNavCheckout);
        topBar.add(btnNavStok);
        topBar.add(btnNavOwner);
        mainBg.add(topBar, BorderLayout.NORTH);

        // --- KARTU LOGIN DI TENGAH ---
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        JPanel card = DataStore.createWhiteCard();
        card.setPreferredSize(new Dimension(430, 440));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel lblLogo = DataStore.createBrandLogo();
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitle = new JLabel("Selamat datang kembali");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitle.setForeground(DataStore.PRIMARY_DARK);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel formPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        formPanel.setOpaque(false);
        formPanel.setMaximumSize(new Dimension(370, 170));

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("SansSerif", Font.BOLD, 12));
        txtEmail = new JTextField();
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        JLabel lblPass = new JLabel("Kata sandi");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 12));
        txtPassword = new JPasswordField();
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        formPanel.add(lblEmail);
        formPanel.add(txtEmail);
        formPanel.add(lblPass);
        formPanel.add(txtPassword);

        // Baris Ingat Saya & Lupa Kata Sandi
        JPanel optionRow = new JPanel(new BorderLayout());
        optionRow.setOpaque(false);
        optionRow.setMaximumSize(new Dimension(370, 30));
        chkIngatSaya = new JCheckBox("Ingat saya");
        chkIngatSaya.setOpaque(false);
        chkIngatSaya.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton btnLupa = new JButton("Lupa kata sandi?");
        btnLupa.setBorderPainted(false);
        btnLupa.setContentAreaFilled(false);
        btnLupa.setForeground(DataStore.PRIMARY_PURPLE);
        btnLupa.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnLupa.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLupa.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Gunakan akun terdaftar atau daftar akun baru melalui tombol Daftar.",
                "Info Akun", JOptionPane.INFORMATION_MESSAGE));

        optionRow.add(chkIngatSaya, BorderLayout.WEST);
        optionRow.add(btnLupa, BorderLayout.EAST);

        // Tombol Masuk
        btnMasuk = DataStore.createPrimaryButton("Masuk");
        btnMasuk.setMaximumSize(new Dimension(370, 42));
        btnMasuk.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMasuk.addActionListener(e -> prosesLogin());

        // Link ke Halaman Registrasi
        btnKeDaftar = new JButton("Belum punya akun? Daftar");
        btnKeDaftar.setBorderPainted(false);
        btnKeDaftar.setContentAreaFilled(false);
        btnKeDaftar.setForeground(DataStore.PRIMARY_PURPLE);
        btnKeDaftar.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnKeDaftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKeDaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKeDaftar.addActionListener(e -> {
            new HalamanRegistrasi().setVisible(true);
            dispose();
        });

        card.add(Box.createVerticalStrut(10));
        card.add(lblLogo);
        card.add(Box.createVerticalStrut(10));
        card.add(lblTitle);
        card.add(Box.createVerticalStrut(20));
        card.add(formPanel);
        card.add(Box.createVerticalStrut(8));
        card.add(optionRow);
        card.add(Box.createVerticalStrut(16));
        card.add(btnMasuk);
        card.add(Box.createVerticalStrut(14));
        card.add(btnKeDaftar);

        centerWrapper.add(card);
        mainBg.add(centerWrapper, BorderLayout.CENTER);
        setContentPane(mainBg);
    }

    private void prosesLogin() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email dan kata sandi wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DataStore.Akun akunCocok = null;
        for (DataStore.Akun akun : DataStore.daftarAkun) {
            if (akun.email.equalsIgnoreCase(email) && akun.password.equals(password)) {
                akunCocok = akun;
                break;
            }
        }

        if (akunCocok == null) {
            JOptionPane.showMessageDialog(this, "Email atau kata sandi tidak sesuai!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Login berhasil: buka akses sesuai role (user / admin / owner)
        DataStore.currentUser = akunCocok;
        JOptionPane.showMessageDialog(this,
                "Login berhasil! Selamat datang, " + akunCocok.nama + " (" + akunCocok.role.toUpperCase() + ")",
                "Sukses", JOptionPane.INFORMATION_MESSAGE);

        switch (akunCocok.role.toLowerCase()) {
            case "owner":
                new HalamanOwnerDashboard().setVisible(true);
                break;
            case "admin":
                new HalamanStokBarang().setVisible(true);
                break;
            default: // "user" / customer
                new HalamanUtama().setVisible(true);
                break;
        }
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HalamanLogin().setVisible(true));
    }
}
