package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HalamanLaporanPenjualan extends JFrame {

    public HalamanLaporanPenjualan() {
        setTitle("C&A's - Laporan Penjualan (OWNER)");
        setSize(980, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new BorderLayout(0, 16));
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

        JButton btnLaporanAktif = DataStore.createPrimaryButton("Laporan");

        leftNav.add(btnDash);
        leftNav.add(btnStok);
        leftNav.add(btnLaporanAktif);

        JPanel rightNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightNav.setOpaque(false);
        JLabel lblOwner = new JLabel("O  Owner");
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

        // --- KONTEN LAPORAN ---
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        // Header Banner
        JPanel banner = DataStore.createWhiteCard();
        banner.setLayout(new BorderLayout());
        banner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
        JLabel lblTitle = new JLabel("Laporan Penjualan");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitle.setForeground(DataStore.PRIMARY_DARK);

        JButton btnPeriode = DataStore.createPrimaryButton("Bulan ini");
        btnPeriode.addActionListener(e -> JOptionPane.showMessageDialog(this, "Menampilkan rekap penjualan periode bulan berjalan."));

        banner.add(lblTitle, BorderLayout.WEST);
        banner.add(btnPeriode, BorderLayout.EAST);

        // Hitung Tambahan Transaksi Baru dari Base Data
        long omzetBase = 48350000L;
        int transaksiBase = 312;
        int itemBase = 549;
        for (int i = 0; i < DataStore.daftarTransaksi.size() - 5; i++) {
            DataStore.Transaksi t = DataStore.daftarTransaksi.get(i);
            omzetBase += t.total;
            transaksiBase += 1;
            itemBase += t.qty;
        }
        long labaKotor = (long) (omzetBase * 0.35);

        // 4 Kartu Statistik
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 14, 0));
        statsGrid.setOpaque(false);
        statsGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 95));

        statsGrid.add(buatStatCard("TOTAL OMZET", DataStore.formatRupiah(omzetBase), "+12,4% dari minggu lalu", new Color(240, 228, 252)));
        statsGrid.add(buatStatCard("TRANSAKSI", String.valueOf(transaksiBase), "rata-rata 45 per hari", new Color(220, 245, 248)));
        statsGrid.add(buatStatCard("ITEM TERJUAL", itemBase + " pcs", "produk terjual", new Color(215, 232, 252)));
        statsGrid.add(buatStatCard("LABA KOTOR", DataStore.formatRupiah(labaKotor), "margin 35%", new Color(175, 185, 230)));

        // Tabel Transaksi Terbaru
        JPanel tableCard = DataStore.createWhiteCard();
        tableCard.setLayout(new BorderLayout(0, 10));

        JLabel lblSub = new JLabel("Transaksi terbaru");
        lblSub.setFont(new Font("SansSerif", Font.BOLD, 14));
        tableCard.add(lblSub, BorderLayout.NORTH);

        String[] kolom = {"NO. TRANSAKSI", "PRODUK", "KATEGORI", "QTY", "TOTAL"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (DataStore.Transaksi t : DataStore.daftarTransaksi) {
            model.addRow(new Object[]{
                    t.noTransaksi,
                    t.namaProduk,
                    t.kategori,
                    t.qty,
                    DataStore.formatRupiah(t.total)
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);

        content.add(banner);
        content.add(Box.createVerticalStrut(14));
        content.add(statsGrid);
        content.add(Box.createVerticalStrut(14));
        content.add(tableCard);

        mainBg.add(content, BorderLayout.CENTER);
        setContentPane(mainBg);
    }

    private JPanel buatStatCard(String judul, String nilai, String ket, Color bg) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(bg);
        p.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel l1 = new JLabel(judul);
        l1.setFont(new Font("SansSerif", Font.BOLD, 10));
        JLabel l2 = new JLabel(nilai);
        l2.setFont(new Font("SansSerif", Font.BOLD, 18));
        l2.setForeground(DataStore.PRIMARY_DARK);
        JLabel l3 = new JLabel(ket);
        l3.setFont(new Font("SansSerif", Font.PLAIN, 11));
        l3.setForeground(DataStore.TEXT_MUTED);

        p.add(l1);
        p.add(Box.createVerticalStrut(4));
        p.add(l2);
        p.add(Box.createVerticalStrut(4));
        p.add(l3);
        return p;
    }
}
