package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanRegistrasi extends JFrame {

    private JTextField txtNama;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JPasswordField txtKonfirmasi;
    private JCheckBox chkSetuju;
    private JButton btnDaftar;
    private JButton btnKembaliLogin;

    public HalamanRegistrasi() {
        setTitle("C&A's - Registrasi");
        setSize(960, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new GridBagLayout());

        JPanel card = DataStore.createWhiteCard();
        card.setPreferredSize(new Dimension(450, 500));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel lblLogo = DataStore.createBrandLogo();
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitle = new JLabel("Buat akun baru");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitle.setForeground(DataStore.PRIMARY_DARK);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Nama Lengkap & Email
        JPanel topFields = new JPanel(new GridLayout(0, 1, 0, 6));
        topFields.setOpaque(false);
        topFields.setMaximumSize(new Dimension(390, 135));

        JLabel lblNama = new JLabel("Nama lengkap");
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 12));
        txtNama = new JTextField();
        txtNama.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("SansSerif", Font.BOLD, 12));
        txtEmail = new JTextField();
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        topFields.add(lblNama);
        topFields.add(txtNama);
        topFields.add(lblEmail);
        topFields.add(txtEmail);

        // Kata Sandi & Konfirmasi (2 Kolom)
        JPanel passGrid = new JPanel(new GridLayout(2, 2, 12, 6));
        passGrid.setOpaque(false);
        passGrid.setMaximumSize(new Dimension(390, 75));

        JLabel lblPass = new JLabel("Kata sandi (Min. 8 karakter)");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 11));
        JLabel lblKonf = new JLabel("Konfirmasi kata sandi");
        lblKonf.setFont(new Font("SansSerif", Font.BOLD, 11));

        txtPassword = new JPasswordField();
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        txtKonfirmasi = new JPasswordField();
        txtKonfirmasi.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        passGrid.add(lblPass);
        passGrid.add(lblKonf);
        passGrid.add(txtPassword);
        passGrid.add(txtKonfirmasi);

        // Checkbox Syarat & Ketentuan
        JPanel checkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        checkPanel.setOpaque(false);
        checkPanel.setMaximumSize(new Dimension(390, 30));
        chkSetuju = new JCheckBox("Saya setuju dengan syarat & ketentuan");
        chkSetuju.setOpaque(false);
        chkSetuju.setFont(new Font("SansSerif", Font.PLAIN, 12));
        checkPanel.add(chkSetuju);

        // Tombol Daftar
        btnDaftar = DataStore.createPrimaryButton("Daftar");
        btnDaftar.setMaximumSize(new Dimension(390, 42));
        btnDaftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDaftar.addActionListener(e -> prosesRegistrasi());

        // Tombol Kembali ke Login
        btnKembaliLogin = new JButton("Sudah punya akun? Masuk di sini");
        btnKembaliLogin.setBorderPainted(false);
        btnKembaliLogin.setContentAreaFilled(false);
        btnKembaliLogin.setForeground(DataStore.PRIMARY_PURPLE);
        btnKembaliLogin.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnKembaliLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKembaliLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKembaliLogin.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });

        card.add(Box.createVerticalStrut(5));
        card.add(lblLogo);
        card.add(Box.createVerticalStrut(8));
        card.add(lblTitle);
        card.add(Box.createVerticalStrut(18));
        card.add(topFields);
        card.add(Box.createVerticalStrut(10));
        card.add(passGrid);
        card.add(Box.createVerticalStrut(10));
        card.add(checkPanel);
        card.add(Box.createVerticalStrut(16));
        card.add(btnDaftar);
        card.add(Box.createVerticalStrut(12));
        card.add(btnKembaliLogin);

        mainBg.add(card);
        setContentPane(mainBg);
    }

    private void prosesRegistrasi() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String konf = new String(txtKonfirmasi.getPassword());

        if (nama.isEmpty() || email.isEmpty() || pass.isEmpty() || konf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (pass.length() < 8) {
            JOptionPane.showMessageDialog(this, "Kata sandi minimal 8 karakter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!pass.equals(konf)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi kata sandi tidak cocok!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!chkSetuju.isSelected()) {
            JOptionPane.showMessageDialog(this, "Silakan centang persetujuan syarat & ketentuan.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (DataStore.Akun a : DataStore.daftarAkun) {
            if (a.email.equalsIgnoreCase(email)) {
                JOptionPane.showMessageDialog(this, "Email sudah terdaftar!", "Registrasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Simpan sebagai role "user" dan arahkan ke Halaman Login
        DataStore.daftarAkun.add(new DataStore.Akun(nama, email, pass, "-", "user"));
        JOptionPane.showMessageDialog(this,
                "Registrasi berhasil! Silakan masuk menggunakan email dan kata sandi yang baru didaftarkan.",
                "Registrasi Sukses", JOptionPane.INFORMATION_MESSAGE);

        new HalamanLogin().setVisible(true);
        dispose();
    }
}
