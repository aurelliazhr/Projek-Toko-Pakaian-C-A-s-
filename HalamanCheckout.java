package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class HalamanCheckout extends JFrame {

    private JTextArea txtAlamat;
    private JRadioButton rbTransfer;
    private JRadioButton rbEwallet;
    private JButton btnBayarSekarang;

    public HalamanCheckout() {
        setTitle("C&A's - Halaman CheckOut");
        setSize(980, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainBg = DataStore.createGradientBackground();
        mainBg.setLayout(new BorderLayout(0, 16));
        mainBg.setBorder(new EmptyBorder(16, 24, 24, 24));

        // --- NAVBAR ATAS ---
        JPanel navbar = DataStore.createWhiteCard();
        navbar.setLayout(new BorderLayout());
        navbar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(10, 20, 10, 20)
        ));

        JPanel navLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 0));
        navLeft.setOpaque(false);
        navLeft.add(DataStore.createBrandLogo());

        JButton btnKembali = DataStore.createOutlineButton("<- Kembali ke Belanja");
        btnKembali.addActionListener(e -> {
            new HalamanUtama().setVisible(true);
            dispose();
        });
        navLeft.add(btnKembali);

        navbar.add(navLeft, BorderLayout.WEST);
        mainBg.add(navbar, BorderLayout.NORTH);

        // --- KONTEN UTAMA (2 KOLOM) ---
        JPanel contentWrapper = new JPanel(new BorderLayout(0, 12));
        contentWrapper.setOpaque(false);

        JLabel lblJudul = new JLabel("Checkout");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblJudul.setForeground(DataStore.PRIMARY_DARK);
        contentWrapper.add(lblJudul, BorderLayout.NORTH);

        JPanel twoCols = new JPanel(new GridLayout(1, 2, 20, 0));
        twoCols.setOpaque(false);

        // KOLOM KIRI: Alamat & Metode Pembayaran
        JPanel leftCol = new JPanel();
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.setOpaque(false);

        JPanel cardAlamat = DataStore.createWhiteCard();
        cardAlamat.setLayout(new BorderLayout(0, 8));
        JLabel lblAlamatTitle = new JLabel("1. Alamat pengiriman");
        lblAlamatTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblAlamatTitle.setForeground(DataStore.PRIMARY_DARK);

        txtAlamat = new JTextArea(4, 25);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        txtAlamat.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DataStore.BORDER_SOFT, 1, true),
                new EmptyBorder(8, 10, 8, 10)
        ));
        cardAlamat.add(lblAlamatTitle, BorderLayout.NORTH);
        cardAlamat.add(new JScrollPane(txtAlamat), BorderLayout.CENTER);

        JPanel cardMetode = DataStore.createWhiteCard();
        cardMetode.setLayout(new GridLayout(3, 1, 0, 8));
        JLabel lblMetodeTitle = new JLabel("2. Metode pembayaran");
        lblMetodeTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblMetodeTitle.setForeground(DataStore.PRIMARY_DARK);

        rbTransfer = new JRadioButton("Transfer Bank", true);
        rbTransfer.setOpaque(false);
        rbTransfer.setFont(new Font("SansSerif", Font.BOLD, 13));

        rbEwallet = new JRadioButton("E-Wallet");
        rbEwallet.setOpaque(false);
        rbEwallet.setFont(new Font("SansSerif", Font.BOLD, 13));

        ButtonGroup bgMetode = new ButtonGroup();
        bgMetode.add(rbTransfer);
        bgMetode.add(rbEwallet);

        cardMetode.add(lblMetodeTitle);
        cardMetode.add(rbTransfer);
        cardMetode.add(rbEwallet);

        leftCol.add(cardAlamat);
        leftCol.add(Box.createVerticalStrut(16));
        leftCol.add(cardMetode);

        // KOLOM KANAN: Ringkasan Pesanan & Bayar Sekarang
        JPanel cardRingkasan = DataStore.createWhiteCard();
        cardRingkasan.setLayout(new BorderLayout(0, 12));

        JLabel lblRingkasanTitle = new JLabel("Ringkasan pesanan");
        lblRingkasanTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblRingkasanTitle.setForeground(DataStore.PRIMARY_DARK);
        cardRingkasan.add(lblRingkasanTitle, BorderLayout.NORTH);

        JPanel listItemPanel = new JPanel();
        listItemPanel.setLayout(new BoxLayout(listItemPanel, BoxLayout.Y_AXIS));
        listItemPanel.setBackground(Color.WHITE);

        for (DataStore.ItemKeranjang item : DataStore.keranjang) {
            JPanel row = new JPanel(new BorderLayout());
            row.setBackground(Color.WHITE);
            row.setBorder(new EmptyBorder(6, 0, 6, 0));

            JLabel lblDetail = new JLabel("<html><b>" + item.produk.nama + "</b><br><font color='gray'>Ukuran "
                    + item.ukuranDipilih + " · Jumlah " + item.jumlah + "</font></html>");
            JLabel lblSub = new JLabel(DataStore.formatRupiah(item.getSubtotal()));
            lblSub.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblSub.setForeground(DataStore.PRIMARY_PURPLE);

            row.add(lblDetail, BorderLayout.WEST);
            row.add(lblSub, BorderLayout.EAST);
            listItemPanel.add(row);
        }

        cardRingkasan.add(new JScrollPane(listItemPanel), BorderLayout.CENTER);

        JPanel footerRingkasan = new JPanel(new BorderLayout(0, 10));
        footerRingkasan.setBackground(Color.WHITE);

        JPanel totalRow = new JPanel(new BorderLayout());
        totalRow.setBackground(Color.WHITE);
        JLabel lblTotalText = new JLabel("Total bayar");
        lblTotalText.setFont(new Font("SansSerif", Font.BOLD, 15));
        JLabel lblTotalAngka = new JLabel(DataStore.formatRupiah(DataStore.getTotalHargaKeranjang()));
        lblTotalAngka.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTotalAngka.setForeground(DataStore.PRIMARY_DARK);
        totalRow.add(lblTotalText, BorderLayout.WEST);
        totalRow.add(lblTotalAngka, BorderLayout.EAST);

        btnBayarSekarang = DataStore.createPrimaryButton("BAYAR SEKARANG");
        btnBayarSekarang.setPreferredSize(new Dimension(300, 44));
        btnBayarSekarang.addActionListener(e -> prosesBayar());

        footerRingkasan.add(totalRow, BorderLayout.NORTH);
        footerRingkasan.add(btnBayarSekarang, BorderLayout.SOUTH);
        cardRingkasan.add(footerRingkasan, BorderLayout.SOUTH);

        twoCols.add(leftCol);
        twoCols.add(cardRingkasan);
        contentWrapper.add(twoCols, BorderLayout.CENTER);

        mainBg.add(contentWrapper, BorderLayout.CENTER);
        setContentPane(mainBg);
    }

    private void prosesBayar() {
        String alamat = txtAlamat.getText().trim();
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat pengiriman wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String metode = rbTransfer.isSelected() ? "Transfer Bank" : "E-Wallet";
        long totalBayar = DataStore.getTotalHargaKeranjang();

        // Kurangi stok & catat ke daftar transaksi laporan penjualan
        for (DataStore.ItemKeranjang item : DataStore.keranjang) {
            item.produk.stok = Math.max(0, item.produk.stok - item.jumlah);
            String kodeTrx = "#TRX-" + DataStore.nomorTransaksiBerikutnya++;
            DataStore.daftarTransaksi.add(0, new DataStore.Transaksi(
                    kodeTrx, item.produk.nama, item.produk.kategori, item.jumlah, item.getSubtotal()
            ));
        }

        DataStore.keranjang.clear();

        JOptionPane.showMessageDialog(this,
                "Pembayaran berhasil melalui " + metode + "!\n"
                        + "Total Dibayar: " + DataStore.formatRupiah(totalBayar) + "\n"
                        + "Pesanan akan dikirim ke: " + alamat,
                "Transaksi Berhasil", JOptionPane.INFORMATION_MESSAGE);

        new HalamanUtama().setVisible(true);
        dispose();
    }
}
