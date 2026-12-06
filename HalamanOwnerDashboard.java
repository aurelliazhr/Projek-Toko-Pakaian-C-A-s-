package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanOwnerDashboard extends JFrame {

    public HalamanOwnerDashboard() {
        setTitle("C&A's - Lihat Produk & Stok (OWNER)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(Color.WHITE);
        root.setBorder(new EmptyBorder(16, 24, 24, 24));

        // --- NAVBAR OWNER ---
        JPanel navbar = DataStore.createWhiteCard();
        navbar.setLayout(new BorderLayout());
        navbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(10, 20, 10, 20)
        ));

        JPanel leftNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        leftNav.setOpaque(false);
        leftNav.add(DataStore.createBrandLogo());

        JButton navDash = DataStore.createPrimaryButton("Dashboard");
        JButton navStok = DataStore.createOutlineButton("Lihat Produk & Stock");
        JButton navLap = DataStore.createOutlineButton("Laporan");

        navStok.addActionListener(e -> {
            new HalamanStokBarang().setVisible(true);
            dispose();
        });
        navLap.addActionListener(e -> {
            new HalamanLaporanPenjualan().setVisible(true);
            dispose();
        });

        leftNav.add(navDash);
        leftNav.add(navStok);
        leftNav.add(navLap);

        JPanel rightNav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightNav.setOpaque(false);
        JLabel lblRole = new JLabel("Ow  Owner");
        lblRole.setFont(new Font("SansSerif", Font.BOLD, 13));
        JButton btnLogout = DataStore.createOutlineButton("Keluar");
        btnLogout.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });
        rightNav.add(lblRole);
        rightNav.add(btnLogout);

        navbar.add(leftNav, BorderLayout.WEST);
        navbar.add(rightNav, BorderLayout.EAST);
        root.add(navbar, BorderLayout.NORTH);

        // --- 3 KARTU MENU UTAMA OWNER ---
        JPanel cardsGrid = new JPanel(new GridLayout(2, 1, 0, 20));
        cardsGrid.setOpaque(false);

        JPanel topTwo = new JPanel(new GridLayout(1, 2, 20, 0));
        topTwo.setOpaque(false);

        // Card 1: Lihat Produk & Stok
        JPanel cardStok = buatMenuCard(
                "Lihat Produk & Stok",
                "BUKA HALAMAN STOK  ->",
                new Color(252, 238, 250),
                () -> {
                    new HalamanStokBarang().setVisible(true);
                    dispose();
                }
        );

        // Card 2: Lihat Laporan Bulanan
        JPanel cardLaporan = buatMenuCard(
                "Lihat Laporan Bulanan",
                "BUKA LAPORAN BULANAN  ->",
                new Color(235, 248, 252),
                () -> {
                    new HalamanLaporanPenjualan().setVisible(true);
                    dispose();
                }
        );

        topTwo.add(cardStok);
        topTwo.add(cardLaporan);

        // Card 3: Tambah Admin
        JPanel cardTambahAdmin = buatMenuCard(
                "Tambah Admin",
                "BUKA HALAMAN ADMIN  ->",
                new Color(238, 242, 255),
                () -> {
                    new HalamanTambahAdmin().setVisible(true);
                    dispose();
                }
        );

        cardsGrid.add(topTwo);
        cardsGrid.add(cardTambahAdmin);
        root.add(cardsGrid, BorderLayout.CENTER);

        setContentPane(root);
    }

    private JPanel buatMenuCard(String judul, String teksTombol, Color bgWarna, Runnable aksi) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(bgWarna);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(32, 28, 32, 28)
        ));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Serif", Font.BOLD, 20));
        lblJudul.setForeground(DataStore.PRIMARY_DARK);
        lblJudul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btn = DataStore.createPrimaryButton(teksTombol);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(e -> aksi.run());

        card.add(Box.createVerticalGlue());
        card.add(lblJudul);
        card.add(Box.createVerticalStrut(18));
        card.add(btn);
        card.add(Box.createVerticalGlue());
        return card;
    }
}
