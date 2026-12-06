package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanStokBarang extends JFrame {

    private JLabel lblJenisProduk, lblTotalUnit, lblStokMenipis, lblStokHabis;
    private JTextField txtNamaProduk, txtStok, txtMinStok, txtHarga, txtCari;
    private JComboBox<String> cmbKategori, cmbGender;
    private JPanel listStokPanel;
    private String filterGender = "Semua";

    public HalamanStokBarang() {
        setTitle("C&A's - Stok Barang");
        setSize(1060, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new BorderLayout(0, 14));
        mainBg.setBorder(new EmptyBorder(14, 24, 20, 24));

        boolean isOwner = DataStore.currentUser != null && "owner".equalsIgnoreCase(DataStore.currentUser.role);

        // --- NAVBAR ---
        JPanel navbar = DataStore.createWhiteCard();
        navbar.setLayout(new BorderLayout());
        navbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(10, 20, 10, 20)
        ));

        JPanel leftNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        leftNav.setOpaque(false);
        leftNav.add(DataStore.createBrandLogo());

        JButton btnDashboard = DataStore.createOutlineButton("Dashboard");
        btnDashboard.addActionListener(e -> {
            if (isOwner) {
                new HalamanOwnerDashboard().setVisible(true);
                dispose();
            } else {
                muatDaftarStok();
            }
        });

        JButton btnAktifStok = DataStore.createPrimaryButton("Lihat Produk & Stok");

        leftNav.add(btnDashboard);
        leftNav.add(btnAktifStok);

        if (isOwner) {
            JButton btnKeAdmin = DataStore.createOutlineButton("Admin");
            btnKeAdmin.addActionListener(e -> {
                new HalamanTambahAdmin().setVisible(true);
                dispose();
            });
            leftNav.add(btnKeAdmin);
        }

        JPanel rightNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightNav.setOpaque(false);
        JLabel lblUser = new JLabel(isOwner ? "Owner" : "Admin Utama");
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 13));
        JButton btnLogout = DataStore.createOutlineButton("Keluar");
        btnLogout.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });
        rightNav.add(lblUser);
        rightNav.add(btnLogout);

        navbar.add(leftNav, BorderLayout.WEST);
        navbar.add(rightNav, BorderLayout.EAST);
        mainBg.add(navbar, BorderLayout.NORTH);

        // --- BODY ---
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        // 4 Kartu Ringkasan Stok
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 14, 0));
        statsGrid.setOpaque(false);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 85));

        lblJenisProduk = new JLabel("0");
        lblTotalUnit = new JLabel("0");
        lblStokMenipis = new JLabel("0");
        lblStokHabis = new JLabel("0");

        statsGrid.add(buatStatCard("JENIS PRODUK", lblJenisProduk, new Color(240, 228, 252)));
        statsGrid.add(buatStatCard("TOTAL UNIT", lblTotalUnit, new Color(220, 245, 248)));
        statsGrid.add(buatStatCard("STOK MENIPIS", lblStokMenipis, new Color(215, 232, 252)));
        statsGrid.add(buatStatCard("STOK HABIS", lblStokHabis, new Color(175, 185, 230)));

        // Panel Tambah Produk
        JPanel cardTambah = DataStore.createWhiteCard();
        cardTambah.setLayout(new BorderLayout(0, 8));
        cardTambah.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        JLabel lblTambahTitle = new JLabel("Tambah produk");
        lblTambahTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        cardTambah.add(lblTambahTitle, BorderLayout.NORTH);

        JPanel formRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formRow.setOpaque(false);

        txtNamaProduk = new JTextField(14);
        txtNamaProduk.setToolTipText("Nama pakaian");
        cmbKategori = new JComboBox<>(new String[]{"Atasan", "Bawahan", "Jaket", "Setelan", "Gaun"});
        cmbGender = new JComboBox<>(new String[]{"Wanita", "Pria"});
        txtStok = new JTextField(4);
        txtMinStok = new JTextField(4);
        txtHarga = new JTextField(8);
        JButton btnSimpan = DataStore.createPrimaryButton("Simpan");
        btnSimpan.addActionListener(e -> tambahProdukBaru());

        formRow.add(new JLabel("Nama:"));
        formRow.add(txtNamaProduk);
        formRow.add(cmbKategori);
        formRow.add(cmbGender);
        formRow.add(new JLabel("Stok:"));
        formRow.add(txtStok);
        formRow.add(new JLabel("Min:"));
        formRow.add(txtMinStok);
        formRow.add(new JLabel("Harga:"));
        formRow.add(txtHarga);
        formRow.add(btnSimpan);

        cardTambah.add(formRow, BorderLayout.CENTER);

        // Panel Daftar Stok
        JPanel cardDaftar = DataStore.createWhiteCard();
        cardDaftar.setLayout(new BorderLayout(0, 10));

        JPanel filterTop = new JPanel(new BorderLayout(0, 8));
        filterTop.setOpaque(false);

        txtCari = new JTextField();
        txtCari.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        txtCari.addActionListener(e -> muatDaftarStok());

        JPanel pillRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pillRow.setOpaque(false);
        JButton btnSemua = DataStore.createOutlineButton("Semua");
        JButton btnWanita = DataStore.createOutlineButton("Wanita");
        JButton btnPria = DataStore.createOutlineButton("Pria");
        JButton btnCari = DataStore.createPrimaryButton("Cari");

        btnSemua.addActionListener(e -> { filterGender = "Semua"; muatDaftarStok(); });
        btnWanita.addActionListener(e -> { filterGender = "Wanita"; muatDaftarStok(); });
        btnPria.addActionListener(e -> { filterGender = "Pria"; muatDaftarStok(); });
        btnCari.addActionListener(e -> muatDaftarStok());

        pillRow.add(btnSemua);
        pillRow.add(btnWanita);
        pillRow.add(btnPria);
        pillRow.add(btnCari);

        filterTop.add(txtCari, BorderLayout.NORTH);
        filterTop.add(pillRow, BorderLayout.SOUTH);
        cardDaftar.add(filterTop, BorderLayout.NORTH);

        listStokPanel = new JPanel();
        listStokPanel.setLayout(new BoxLayout(listStokPanel, BoxLayout.Y_AXIS));
        listStokPanel.setBackground(Color.WHITE);

        JScrollPane scrollStok = new JScrollPane(listStokPanel);
        scrollStok.setBorder(null);
        cardDaftar.add(scrollStok, BorderLayout.CENTER);

        body.add(statsGrid);
        body.add(Box.createVerticalStrut(12));
        body.add(cardTambah);
        body.add(Box.createVerticalStrut(12));
        body.add(cardDaftar);

        mainBg.add(body, BorderLayout.CENTER);
        muatDaftarStok();
        setContentPane(mainBg);
    }

    private JPanel buatStatCard(String label, JLabel nilaiLabel, Color warna) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setBackground(warna);
        p.setBorder(new EmptyBorder(12, 16, 12, 16));
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 10));
        lbl.setForeground(DataStore.PRIMARY_DARK);
        nilaiLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        nilaiLabel.setForeground(DataStore.PRIMARY_DARK);
        p.add(lbl, BorderLayout.NORTH);
        p.add(nilaiLabel, BorderLayout.CENTER);
        return p;
    }

    private void tambahProdukBaru() {
        try {
            String nama = txtNamaProduk.getText().trim().toUpperCase();
            int stok = Integer.parseInt(txtStok.getText().trim());
            int min = Integer.parseInt(txtMinStok.getText().trim());
            long harga = Long.parseLong(txtHarga.getText().trim());

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama pakaian wajib diisi!");
                return;
            }

            String kat = (String) cmbKategori.getSelectedItem();
            String gen = (String) cmbGender.getSelectedItem();

            DataStore.daftarProduk.add(new DataStore.Produk(
                    nama, kat, gen, harga, stok, min, "S, M, L", new Color(185, 195, 220)
            ));

            txtNamaProduk.setText("");
            txtStok.setText("");
            txtMinStok.setText("");
            txtHarga.setText("");
            muatDaftarStok();
            JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Stok, Min, dan Harga harus berupa angka!", "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void muatDaftarStok() {
        listStokPanel.removeAll();
        String keyword = txtCari.getText().trim().toLowerCase();

        int jenis = DataStore.daftarProduk.size();
        int totalUnit = 0;
        int menipis = 0;
        int habis = 0;

        for (DataStore.Produk p : DataStore.daftarProduk) {
            totalUnit += p.stok;
            if (p.stok == 0) habis++;
            else if (p.stok <= p.minStok) menipis++;

            if (!filterGender.equals("Semua") && !p.gender.equalsIgnoreCase(filterGender)) continue;
            if (!keyword.isEmpty() && !p.nama.toLowerCase().contains(keyword)) continue;

            JPanel row = new JPanel(new GridLayout(1, 6, 8, 0));
            row.setBackground(Color.WHITE);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, DataStore.BORDER_SOFT));

            JLabel lblNama = new JLabel(p.nama);
            lblNama.setFont(new Font("SansSerif", Font.BOLD, 12));

            JLabel lblKat = new JLabel(p.kategori + " (" + p.gender + ")");
            JLabel lblHarga = new JLabel(DataStore.formatRupiah(p.harga));
            JLabel lblMin = new JLabel("Min: " + p.minStok);

            // Kontrol - Stok +
            JPanel stokCtrl = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
            stokCtrl.setOpaque(false);
            JButton btnMin = DataStore.createOutlineButton("-");
            btnMin.setMargin(new Insets(2, 8, 2, 8));
            JLabel lblStokVal = new JLabel(String.valueOf(p.stok));
            lblStokVal.setFont(new Font("SansSerif", Font.BOLD, 12));
            JButton btnPlus = DataStore.createOutlineButton("+");
            btnPlus.setMargin(new Insets(2, 8, 2, 8));

            btnMin.addActionListener(e -> {
                if (p.stok > 0) p.stok--;
                muatDaftarStok();
            });
            btnPlus.addActionListener(e -> {
                p.stok++;
                muatDaftarStok();
            });

            stokCtrl.add(btnMin);
            stokCtrl.add(lblStokVal);
            stokCtrl.add(btnPlus);

            // Status Badge
            String statusText = (p.stok == 0) ? "Habis" : (p.stok <= p.minStok ? "Menipis" : "Aman");
            JLabel lblStatus = new JLabel(statusText, SwingConstants.CENTER);
            lblStatus.setFont(new Font("SansSerif", Font.BOLD, 11));
            lblStatus.setForeground(p.stok == 0 ? Color.RED : (p.stok <= p.minStok ? new Color(200, 130, 0) : new Color(20, 150, 110)));

            row.add(lblNama);
            row.add(lblKat);
            row.add(lblHarga);
            row.add(lblMin);
            row.add(stokCtrl);
            row.add(lblStatus);

            listStokPanel.add(row);
        }

        lblJenisProduk.setText(String.valueOf(jenis));
        lblTotalUnit.setText(String.valueOf(totalUnit));
        lblStokMenipis.setText(String.valueOf(menipis));
        lblStokHabis.setText(String.valueOf(habis));

        listStokPanel.revalidate();
        listStokPanel.repaint();
    }
}
