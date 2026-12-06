package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanUtama extends JFrame {

    private JPanel gridProdukPanel;
    private JLabel lblKeranjang;
    private String filterGender = "SEMUA";

    public HalamanUtama() {
        setTitle("C&A's - Halaman Utama");
        setSize(1080, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        // --- TOP NAVBAR ---
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(Color.WHITE);
        navbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 1, 0, DataStore.PRIMARY_PURPLE),
                new EmptyBorder(12, 24, 12, 24)
        ));

        JPanel leftNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        leftNav.setOpaque(false);
        leftNav.add(DataStore.createBrandLogo());

        JButton btnSemua = DataStore.createOutlineButton("SEMUA KOLEKSI");
        JButton btnWanita = DataStore.createOutlineButton("WANITA");
        JButton btnPria = DataStore.createOutlineButton("PRIA");

        btnSemua.addActionListener(e -> { filterGender = "SEMUA"; muatProduk(); });
        btnWanita.addActionListener(e -> { filterGender = "Wanita"; muatProduk(); });
        btnPria.addActionListener(e -> { filterGender = "Pria"; muatProduk(); });

        leftNav.add(btnSemua);
        leftNav.add(btnWanita);
        leftNav.add(btnPria);

        JPanel rightNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightNav.setOpaque(false);

        lblKeranjang = new JLabel("Keranjang (" + DataStore.getTotalItemKeranjang() + ")");
        lblKeranjang.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblKeranjang.setForeground(DataStore.PRIMARY_DARK);

        String namaUser = (DataStore.currentUser != null) ? DataStore.currentUser.nama.toUpperCase() : "PELANGGAN";
        JLabel lblSalam = new JLabel("SELAMAT DATANG, " + namaUser);
        lblSalam.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSalam.setForeground(DataStore.TEXT_MUTED);

        JButton btnLogout = DataStore.createOutlineButton("Keluar");
        btnLogout.addActionListener(e -> {
            DataStore.keranjang.clear();
            new HalamanLogin().setVisible(true);
            dispose();
        });

        rightNav.add(lblKeranjang);
        rightNav.add(lblSalam);
        rightNav.add(btnLogout);

        navbar.add(leftNav, BorderLayout.WEST);
        navbar.add(rightNav, BorderLayout.EAST);
        root.add(navbar, BorderLayout.NORTH);

        // --- GRID KATALOG PRODUK ---
        gridProdukPanel = new JPanel(new GridLayout(0, 4, 18, 18));
        gridProdukPanel.setBackground(Color.WHITE);
        gridProdukPanel.setBorder(new EmptyBorder(20, 24, 20, 24));

        JScrollPane scrollPane = new JScrollPane(gridProdukPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        root.add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM BAR DENGAN BUTTON CHECKOUT ---
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 14));
        bottomBar.setBackground(Color.WHITE);
        bottomBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, DataStore.BORDER_SOFT));

        JButton btnCheckout = DataStore.createPrimaryButton("CHECKOUT  ->");
        btnCheckout.setPreferredSize(new Dimension(260, 42));
        btnCheckout.addActionListener(e -> {
            if (DataStore.keranjang.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Pilih minimal 1 produk terlebih dahulu sebelum Checkout!",
                        "Keranjang Kosong", JOptionPane.WARNING_MESSAGE);
                return;
            }
            new HalamanCheckout().setVisible(true);
            dispose();
        });

        bottomBar.add(btnCheckout);
        root.add(bottomBar, BorderLayout.SOUTH);

        muatProduk();
        setContentPane(root);
    }

    private void muatProduk() {
        gridProdukPanel.removeAll();

        for (DataStore.Produk p : DataStore.daftarProduk) {
            if (!filterGender.equals("SEMUA") && !p.gender.equalsIgnoreCase(filterGender)) {
                continue;
            }

            JPanel card = new JPanel(new BorderLayout(0, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(DataStore.BORDER_SOFT, 1, true),
                    new EmptyBorder(10, 10, 12, 10)
            ));

            // Area Gambar Produk + Badge Stok
            JPanel previewBox = new JPanel(new BorderLayout());
            previewBox.setBackground(p.warnaCard);
            previewBox.setPreferredSize(new Dimension(200, 175));
            previewBox.setBorder(new EmptyBorder(8, 8, 8, 8));

            JLabel badgeStok = new JLabel(" STOK: " + p.stok + " ");
            badgeStok.setOpaque(true);
            badgeStok.setBackground(Color.WHITE);
            badgeStok.setFont(new Font("SansSerif", Font.BOLD, 10));
            badgeStok.setForeground(DataStore.PRIMARY_DARK);

            JPanel topBadgeWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            topBadgeWrap.setOpaque(false);
            topBadgeWrap.add(badgeStok);

            JLabel lblKategoriBadge = new JLabel(p.kategori.toUpperCase(), SwingConstants.CENTER);
            lblKategoriBadge.setForeground(Color.WHITE);
            lblKategoriBadge.setFont(new Font("SansSerif", Font.BOLD, 14));

            previewBox.add(topBadgeWrap, BorderLayout.NORTH);
            previewBox.add(lblKategoriBadge, BorderLayout.CENTER);

            // Info Produk & Tombol Pilih Produk
            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
            infoPanel.setOpaque(false);

            JLabel lblNama = new JLabel(p.nama);
            lblNama.setFont(new Font("SansSerif", Font.BOLD, 12));
            lblNama.setForeground(DataStore.PRIMARY_DARK);

            JLabel lblHarga = new JLabel(DataStore.formatRupiah(p.harga));
            lblHarga.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblHarga.setForeground(DataStore.PRIMARY_PURPLE);

            JLabel lblUkuran = new JLabel("Ukuran: " + p.ukuran);
            lblUkuran.setFont(new Font("SansSerif", Font.PLAIN, 11));
            lblUkuran.setForeground(DataStore.TEXT_MUTED);

            JButton btnPilih = DataStore.createPrimaryButton(p.stok > 0 ? "+ Pilih Produk" : "Stok Habis");
            btnPilih.setEnabled(p.stok > 0);
            btnPilih.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
            btnPilih.addActionListener(e -> pilihProduk(p));

            infoPanel.add(lblNama);
            infoPanel.add(Box.createVerticalStrut(3));
            infoPanel.add(lblHarga);
            infoPanel.add(Box.createVerticalStrut(2));
            infoPanel.add(lblUkuran);
            infoPanel.add(Box.createVerticalStrut(8));
            infoPanel.add(btnPilih);

            card.add(previewBox, BorderLayout.NORTH);
            card.add(infoPanel, BorderLayout.CENTER);
            gridProdukPanel.add(card);
        }

        gridProdukPanel.revalidate();
        gridProdukPanel.repaint();
    }

    private void pilihProduk(DataStore.Produk p) {
        String[] opsiUkuran = p.ukuran.split(",\\s*");
        String ukuranDipilih = (String) JOptionPane.showInputDialog(
                this,
                "Pilih ukuran untuk " + p.nama + ":",
                "Pilih Produk",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opsiUkuran,
                opsiUkuran[0]
        );

        if (ukuranDipilih != null) {
            int jumlahDiKeranjang = 0;
            for (DataStore.ItemKeranjang item : DataStore.keranjang) {
                if (item.produk == p) jumlahDiKeranjang += item.jumlah;
            }
            if (jumlahDiKeranjang + 1 > p.stok) {
                JOptionPane.showMessageDialog(this, "Jumlah melebihi stok tersedia (" + p.stok + ")!", "Stok Terbatas", JOptionPane.WARNING_MESSAGE);
                return;
            }
            DataStore.tambahKeKeranjang(p, ukuranDipilih);
            lblKeranjang.setText("Keranjang (" + DataStore.getTotalItemKeranjang() + ")");
            JOptionPane.showMessageDialog(this, p.nama + " (Ukuran " + ukuranDipilih + ") ditambahkan ke keranjang.");
        }
    }
}
