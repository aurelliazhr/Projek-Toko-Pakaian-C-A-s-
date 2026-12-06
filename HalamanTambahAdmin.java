package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanTambahAdmin extends JFrame {

    private JTextField txtNamaAdmin;
    private JTextField txtEmailAdmin;
    private JTextField txtTelepon;
    private JPasswordField txtSandiSementara;

    public HalamanTambahAdmin() {
        setTitle("C&A's - Tambah Admin");
        setSize(960, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new BorderLayout(0, 18));
        mainBg.setBorder(new EmptyBorder(16, 24, 24, 24));

        // --- NAVBAR ---
        JPanel navbar = DataStore.createWhiteCard();
        navbar.setLayout(new BorderLayout());
        navbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(10, 20, 10, 20)
        ));

        JPanel leftNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        leftNav.setOpaque(false);
        leftNav.add(DataStore.createBrandLogo());

        JButton btnDash = DataStore.createOutlineButton("Dashboard");
        btnDash.addActionListener(e -> {
            new HalamanOwnerDashboard().setVisible(true);
            dispose();
        });

        JButton btnStok = DataStore.createOutlineButton("Lihat Produk & Stock");
        btnStok.addActionListener(e -> {
            new HalamanStokBarang().setVisible(true);
            dispose();
        });

        JButton btnAdminAktif = DataStore.createPrimaryButton("Admin");

        leftNav.add(btnDash);
        leftNav.add(btnStok);
        leftNav.add(btnAdminAktif);

        JPanel rightNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightNav.setOpaque(false);
        JLabel lblOwner = new JLabel("Ow  Owner");
        lblOwner.setFont(new Font("SansSerif", Font.BOLD, 13));
        JButton btnLogout = DataStore.createOutlineButton("Keluar");
        btnLogout.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });
        rightNav.add(lblOwner);
        rightNav.add(btnLogout);

        navbar.add(leftNav, BorderLayout.WEST);
        navbar.add(rightNav, BorderLayout.EAST);
        mainBg.add(navbar, BorderLayout.NORTH);

        // --- FORM TAMBAH ADMIN ---
        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setOpaque(false);

        JLabel lblPageTitle = new JLabel("Tambah admin");
        lblPageTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblPageTitle.setForeground(DataStore.PRIMARY_DARK);
        centerPanel.add(lblPageTitle, BorderLayout.NORTH);

        JPanel cardForm = DataStore.createWhiteCard();
        cardForm.setLayout(new BorderLayout(0, 18));

        JLabel lblSection = new JLabel("Data admin baru");
        lblSection.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblSection.setForeground(DataStore.PRIMARY_DARK);
        cardForm.add(lblSection, BorderLayout.NORTH);

        JPanel fieldsGrid = new JPanel(new GridLayout(4, 2, 18, 8));
        fieldsGrid.setOpaque(false);

        JLabel lblNama = new JLabel("Nama lengkap");
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("SansSerif", Font.BOLD, 12));

        txtNamaAdmin = new JTextField();
        txtNamaAdmin.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        txtEmailAdmin = new JTextField();
        txtEmailAdmin.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        JLabel lblTelp = new JLabel("No. telepon");
        lblTelp.setFont(new Font("SansSerif", Font.BOLD, 12));
        JLabel lblSandi = new JLabel("Kata sandi sementara (Min. 8 karakter)");
        lblSandi.setFont(new Font("SansSerif", Font.BOLD, 12));

        txtTelepon = new JTextField();
        txtTelepon.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        txtSandiSementara = new JPasswordField();
        txtSandiSementara.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));

        fieldsGrid.add(lblNama);
        fieldsGrid.add(lblEmail);
        fieldsGrid.add(txtNamaAdmin);
        fieldsGrid.add(txtEmailAdmin);
        fieldsGrid.add(lblTelp);
        fieldsGrid.add(lblSandi);
        fieldsGrid.add(txtTelepon);
        fieldsGrid.add(txtSandiSementara);

        cardForm.add(fieldsGrid, BorderLayout.CENTER);

        // Tombol Simpan Admin & Batal
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        btnRow.setOpaque(false);

        JButton btnSimpanAdmin = DataStore.createPrimaryButton("Simpan admin");
        btnSimpanAdmin.addActionListener(e -> simpanAdmin());

        JButton btnBatal = DataStore.createOutlineButton("Batal");
        btnBatal.addActionListener(e -> {
            new HalamanOwnerDashboard().setVisible(true);
            dispose();
        });

        btnRow.add(btnSimpanAdmin);
        btnRow.add(btnBatal);
        cardForm.add(btnRow, BorderLayout.SOUTH);

        centerPanel.add(cardForm, BorderLayout.CENTER);
        mainBg.add(centerPanel, BorderLayout.CENTER);
        setContentPane(mainBg);
    }

    private void simpanAdmin() {
        String nama = txtNamaAdmin.getText().trim();
        String email = txtEmailAdmin.getText().trim();
        String telp = txtTelepon.getText().trim();
        String sandi = new String(txtSandiSementara.getPassword());

        if (nama.isEmpty() || email.isEmpty() || telp.isEmpty() || sandi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data admin baru wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (sandi.length() < 8) {
            JOptionPane.showMessageDialog(this, "Kata sandi sementara minimal 8 karakter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (DataStore.Akun a : DataStore.daftarAkun) {
            if (a.email.equalsIgnoreCase(email)) {
                JOptionPane.showMessageDialog(this, "Email sudah terdaftar!", "Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        DataStore.daftarAkun.add(new DataStore.Akun(nama, email, sandi, telp, "admin"));
        JOptionPane.showMessageDialog(this,
                "Akun admin baru (" + nama + ") berhasil disimpan dan sudah bisa digunakan untuk login!",
                "Sukses", JOptionPane.INFORMATION_MESSAGE);

        txtNamaAdmin.setText("");
        txtEmailAdmin.setText("");
        txtTelepon.setText("");
        txtSandiSementara.setText("");
    }
}
