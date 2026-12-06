package tokobaju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;

public class DataStore {

    // --- WARNA TEMA C&A's ---
    public static final Color BG_PINK = new Color(248, 224, 245);
    public static final Color BG_BLUE = new Color(210, 232, 252);
    public static final Color PRIMARY_PURPLE = new Color(142, 132, 200);
    public static final Color PRIMARY_DARK = new Color(36, 42, 68);
    public static final Color TEXT_MUTED = new Color(115, 122, 145);
    public static final Color BORDER_SOFT = new Color(224, 228, 240);

    // --- MODEL DATA ---
    public static class Akun {
        public String nama;
        public String email;
        public String password;
        public String noTelepon;
        public String role; // "user", "admin", "owner"

        public Akun(String nama, String email, String password, String noTelepon, String role) {
            this.nama = nama;
            this.email = email;
            this.password = password;
            this.noTelepon = noTelepon;
            this.role = role;
        }
    }

    public static class Produk {
        public String nama;
        public String kategori; // "Atasan", "Bawahan", "Jaket", "Setelan", "Gaun"
        public String gender;   // "Wanita", "Pria"
        public long harga;
        public int stok;
        public int minStok;
        public String ukuran;
        public Color warnaCard;

        public Produk(String nama, String kategori, String gender, long harga, int stok, int minStok, String ukuran, Color warnaCard) {
            this.nama = nama;
            this.kategori = kategori;
            this.gender = gender;
            this.harga = harga;
            this.stok = stok;
            this.minStok = minStok;
            this.ukuran = ukuran;
            this.warnaCard = warnaCard;
        }
    }

    public static class ItemKeranjang {
        public Produk produk;
        public String ukuranDipilih;
        public int jumlah;

        public ItemKeranjang(Produk produk, String ukuranDipilih, int jumlah) {
            this.produk = produk;
            this.ukuranDipilih = ukuranDipilih;
            this.jumlah = jumlah;
        }

        public long getSubtotal() {
            return produk.harga * jumlah;
        }
    }

    public static class Transaksi {
        public String noTransaksi;
        public String namaProduk;
        public String kategori;
        public int qty;
        public long total;

        public Transaksi(String noTransaksi, String namaProduk, String kategori, int qty, long total) {
            this.noTransaksi = noTransaksi;
            this.namaProduk = namaProduk;
            this.kategori = kategori;
            this.qty = qty;
            this.total = total;
        }
    }

    // --- PENYIMPANAN DATA STATIC ---
    public static final List<Akun> daftarAkun = new ArrayList<>();
    public static final List<Produk> daftarProduk = new ArrayList<>();
    public static final List<ItemKeranjang> keranjang = new ArrayList<>();
    public static final List<Transaksi> daftarTransaksi = new ArrayList<>();

    public static Akun currentUser = null;
    public static int nomorTransaksiBerikutnya = 1043;

    static {
        // Akun Bawaan untuk 3 Role
        daftarAkun.add(new Akun("Owner Utama", "owner@ca.com", "owner123", "081200000001", "owner"));
        daftarAkun.add(new Akun("Admin Utama", "admin@ca.com", "admin123", "081200000002", "admin"));
        daftarAkun.add(new Akun("Pelanggan Demo", "user@ca.com", "user123", "081200000003", "user"));

        // Produk Awal (Sesuai Katalog & Daftar Stok)
        daftarProduk.add(new Produk("CARDIGAN RAJUTAN HALUS", "Atasan", "Wanita", 299900, 22, 5, "S, M, L", new Color(215, 165, 145)));
        daftarProduk.add(new Produk("BLUS RENDA EDITORIAL", "Atasan", "Wanita", 349900, 16, 5, "XS, S, M, L", new Color(225, 228, 232)));
        daftarProduk.add(new Produk("SETELAN BLAZER CROP", "Setelan", "Wanita", 499900, 14, 5, "S, M, L", new Color(195, 180, 165)));
        daftarProduk.add(new Produk("KEMEJA KOTAK KASUAL", "Atasan", "Pria", 279900, 19, 5, "M, L, XL", new Color(145, 165, 185)));
        daftarProduk.add(new Produk("DRESS MIDI SUTRA MUTIARA", "Gaun", "Wanita", 429900, 4, 5, "S, M", new Color(235, 130, 140)));
        daftarProduk.add(new Produk("JAKET PUFFER HOODIE", "Jaket", "Wanita", 599900, 11, 5, "M, L", new Color(190, 165, 130)));
        daftarProduk.add(new Produk("CELANA RAJUT WIDE-LEG", "Bawahan", "Wanita", 329900, 25, 8, "S, M, L", new Color(225, 185, 175)));
        daftarProduk.add(new Produk("KARDIGAN LINEN RINGAN", "Jaket", "Pria", 379900, 0, 5, "M, L, XL", new Color(120, 135, 165)));

        // Riwayat Transaksi Awal (Sesuai Laporan Penjualan)
        daftarTransaksi.add(new Transaksi("#TRX-1042", "Kemeja Denim Biru", "Atasan", 2, 438000));
        daftarTransaksi.add(new Transaksi("#TRX-1041", "Gaun Merah Panjang", "Gaun", 1, 329000));
        daftarTransaksi.add(new Transaksi("#TRX-1040", "Setelan Jas Navy", "Setelan", 1, 549000));
        daftarTransaksi.add(new Transaksi("#TRX-1039", "Blouse Bunga Putih", "Atasan", 3, 564000));
        daftarTransaksi.add(new Transaksi("#TRX-1038", "Mantel Camel", "Jaket", 1, 498000));
    }

    public static String formatRupiah(long angka) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return "Rp " + df.format(angka);
    }

    public static void tambahKeKeranjang(Produk p, String ukuran) {
        for (ItemKeranjang item : keranjang) {
            if (item.produk == p && item.ukuranDipilih.equals(ukuran)) {
                item.jumlah++;
                return;
            }
        }
        keranjang.add(new ItemKeranjang(p, ukuran, 1));
    }

    public static int getTotalItemKeranjang() {
        int total = 0;
        for (ItemKeranjang item : keranjang) {
            total += item.jumlah;
        }
        return total;
    }

    public static long getTotalHargaKeranjang() {
        long total = 0;
        for (ItemKeranjang item : keranjang) {
            total += item.getSubtotal();
        }
        return total;
    }

    // --- HELPER KOMPONEN UI ---
    public static JPanel createGradientBackground() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, BG_PINK, getWidth(), getHeight(), BG_BLUE);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    public static JPanel createWhiteCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(20, 24, 20, 24)
        ));
        return panel;
    }

    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(PRIMARY_PURPLE);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JButton createOutlineButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.WHITE);
        btn.setForeground(PRIMARY_DARK);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_SOFT, 1, true),
                new EmptyBorder(7, 14, 7, 14)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JLabel createBrandLogo() {
        JLabel logo = new JLabel("C&A's");
        logo.setFont(new Font("Serif", Font.BOLD, 24));
        logo.setForeground(PRIMARY_DARK);
        return logo;
    }
}
