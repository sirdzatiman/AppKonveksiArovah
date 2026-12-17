/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view.popup;

import model.modelPesanan;
import java.sql.Date;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.awt.Graphics2D;
import java.awt.print.PrinterJob;
import java.awt.print.PrinterException;
import java.awt.print.Printable;
import java.awt.print.PageFormat;
import javax.swing.JOptionPane;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import model.modelProfilUsaha;

/**
 *
 * @author Sirdzat
 */
public class cetakStruk extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(cetakStruk.class.getName());

    /**
     * Creates new form cetakStruk
     */
    public cetakStruk(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        // Mengunci lebar area struk
        int tinggi = jPanel5.getPreferredSize().height;

        jPanel5.setPreferredSize(
                new java.awt.Dimension(375, tinggi)
        );

        jPanel5.setMinimumSize(
                new java.awt.Dimension(375, 0)
        );

        jLabel36.setText("");
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setVerticalAlignment(javax.swing.SwingConstants.CENTER);

        setLocationRelativeTo(parent);
    }

    private void muatLogoProfil(String lokasiLogo) {

        if (lokasiLogo == null || lokasiLogo.trim().isEmpty()) {
            jLabel36.setIcon(null);
            jLabel36.setText("");
            return;
        }

        File file = new File(lokasiLogo);

        if (file.exists()) {

            ImageIcon icon = new ImageIcon(lokasiLogo);

            int lebarAsli = icon.getIconWidth();
            int tinggiAsli = icon.getIconHeight();

            // Ukuran maksimal logo
            int ukuran = 90;

            // Mempertahankan proporsi gambar
            double skala = Math.min(
                    (double) ukuran / lebarAsli,
                    (double) ukuran / tinggiAsli
            );

            int lebarBaru = (int) (lebarAsli * skala);
            int tinggiBaru = (int) (tinggiAsli * skala);

            Image gambar = icon.getImage().getScaledInstance(
                    lebarBaru,
                    tinggiBaru,
                    Image.SCALE_SMOOTH
            );

            jLabel36.setIcon(new ImageIcon(gambar));
            jLabel36.setText("");
            jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            jLabel36.setVerticalAlignment(javax.swing.SwingConstants.CENTER);

        } else {

            System.out.println("File logo tidak ditemukan: " + lokasiLogo);
            jLabel36.setIcon(null);
            jLabel36.setText("");
        }
    }
    private modelPesanan pesanan;

    private static final int LEBAR_TEKS_STRUK = 300;

    private String bungkusTeks(javax.swing.JLabel label, String teks) {
        if (teks == null || teks.trim().isEmpty()) {
            return "";
        }

        java.awt.FontMetrics fm = label.getFontMetrics(label.getFont());
        java.util.List<String> daftarBaris = new java.util.ArrayList<>();

        // Enter dari pengguna tetap dipertahankan
        for (String paragraf : teks.trim().split("\\R")) {
            // Beri spasi setelah koma agar alamat bisa dipecah di situ
            String rapi = paragraf.replaceAll(",(?=[^\\s\\d])", ", ").trim();
            String baris = "";

            for (String kata : rapi.split("\\s+")) {
                String calon = baris.isEmpty() ? kata : baris + " " + kata;

                if (fm.stringWidth(calon) <= LEBAR_TEKS_STRUK) {
                    baris = calon;
                    continue;
                }

                if (!baris.isEmpty()) {
                    daftarBaris.add(baris);
                    baris = "";
                }

                // Pecah kata yang lebih panjang dari lebar struk
                for (char c : kata.toCharArray()) {
                    if (!baris.isEmpty()
                            && fm.stringWidth(baris + c) > LEBAR_TEKS_STRUK) {
                        daftarBaris.add(baris);
                        baris = "";
                    }
                    baris += c;
                }
            }

            daftarBaris.add(baris);
        }

        String isi = String.join("\n", daftarBaris)
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\n", "<br>");

        return "<html><div style='text-align:center;'>" + isi + "</div></html>";
    }

    private void aturTinggiStruk() {
        jPanel5.setPreferredSize(null);
        int tinggi = jPanel5.getPreferredSize().height;
        jPanel5.setPreferredSize(new java.awt.Dimension(375, tinggi));
        jPanel5.revalidate();
        jPanel5.repaint();
    }

    private void muatProfilUsaha() {

        if (pesanan == null) {
            return;
        }
        modelProfilUsaha profil = new modelProfilUsaha().tampil();

        if (profil == null) {
            System.out.println("Data profil usaha tidak ditemukan.");
            return;
        }

        lblNamaAplikasi.setText(profil.getNamaAplikasi());
        lblAlamat.setText(bungkusTeks(lblAlamat, profil.getAlamat()));
        lblWa.setText(profil.getNoTelepon());
        muatLogoProfil(profil.getLogo());
        lblFooter.setText(bungkusTeks(lblFooter, profil.getFooterStruk()));
        aturTinggiStruk();
    }
    private int tunai;
    private int jumlahDibayar;
    private int kembalian;
    private Date tanggalBayar;

    public void setData(
            modelPesanan pesanan,
            int tunai,
            int jumlahDibayar,
            int kembalian,
            Date tanggalBayar) {

        this.pesanan = pesanan;
        this.tunai = tunai;
        this.jumlahDibayar = jumlahDibayar;
        this.kembalian = kembalian;
        this.tanggalBayar = tanggalBayar;

        if (pesanan == null) {
            JOptionPane.showMessageDialog(
                    this, "Data pesanan tidak ditemukan."
            );
            return;
        }

        NumberFormat nf = NumberFormat.getNumberInstance(
                new Locale("id", "ID")
        );

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Nomor transaksi
        lblTrx.setText(pesanan.getNoPesanan());

        // Tanggal pembayaran
        lblTanggal.setText(
                tanggalBayar == null ? "-" : sdf.format(tanggalBayar)
        );

        // Informasi pelanggan
        lblNama.setText(pesanan.getNamaPelanggan());

        // Informasi item
        lblItem.setText(pesanan.getItem());

        // Informasi ukuran
        StringBuilder ukuran = new StringBuilder();

        if (pesanan.getUkuranS() > 0) {
            ukuran.append("S ").append(pesanan.getUkuranS()).append(", ");
        }

        if (pesanan.getUkuranM() > 0) {
            ukuran.append("M ").append(pesanan.getUkuranM()).append(", ");
        }

        if (pesanan.getUkuranL() > 0) {
            ukuran.append("L ").append(pesanan.getUkuranL()).append(", ");
        }

        if (pesanan.getUkuranXl() > 0) {
            ukuran.append("XL ").append(pesanan.getUkuranXl()).append(", ");
        }

        if (ukuran.length() > 0) {
            ukuran.setLength(ukuran.length() - 2);
        }

        lblUkuran.setText(
                ukuran.length() == 0 ? "-" : ukuran.toString()
        );

        // Informasi pembayaran
        int totalTagihan = pesanan.getTotalHarga()
                + pesanan.getBiayaTambahan();

        lblTotalHarga.setText("Rp " + nf.format(totalTagihan));
        lblDp.setText("Rp " + nf.format(pesanan.getDp()));

        lblSisa.setText(
                "Rp " + nf.format(pesanan.getSisaPembayaran())
        );

        lblTunai.setText("Rp " + nf.format(tunai));
        lblKembalian.setText("Rp " + nf.format(kembalian));

        // Status pembayaran
        lblStatus.setText(
                "lunas".equalsIgnoreCase(pesanan.getStatusPembayaran())
                ? "STATUS LUNAS"
                : "STATUS BELUM LUNAS"
        );
        // Memuat profil usaha dan logo terbaru
        muatProfilUsaha();
    }

    private void cetakKePrinter() {

        if (pesanan == null) {
            JOptionPane.showMessageDialog(this, "Data pesanan tidak ditemukan.");
            return;
        }

        try {

            PrinterJob job = PrinterJob.getPrinterJob();

            job.setJobName("Struk Pembayaran "
                    + pesanan.getNoPesanan());

            // Menggunakan pengaturan kertas dari driver printer
            PageFormat format = job.defaultPage();

            double lebar = format.getImageableWidth();
            double tinggi = format.getImageableHeight();

            if (lebar <= 0 || tinggi <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Ukuran kertas printer belum valid. "
                        + "Periksa pengaturan POS-58-Series."
                );
                return;
            }

            job.setPrintable((graphics, pageFormat, pageIndex) -> {

                if (pageIndex > 0) {
                    return Printable.NO_SUCH_PAGE;
                }

                Graphics2D g2 = (Graphics2D) graphics.create();

                int lebarPanel = jPanel5.getWidth();
                int tinggiPanel = jPanel5.getHeight();

                if (lebarPanel <= 0 || tinggiPanel <= 0) {
                    g2.dispose();
                    return Printable.NO_SUCH_PAGE;
                }

                double skalaX
                        = pageFormat.getImageableWidth() / lebarPanel;

                double skalaY
                        = pageFormat.getImageableHeight() / tinggiPanel;

                double skala = Math.min(skalaX, skalaY);

                g2.translate(
                        pageFormat.getImageableX(),
                        pageFormat.getImageableY()
                );

                g2.scale(skala, skala);

                // Cetak hanya bagian struk
                jPanel5.printAll(g2);

                g2.dispose();

                return Printable.PAGE_EXISTS;
            }, format);

            // Dialog pemilihan printer
            if (job.printDialog()) {

                job.print();

                JOptionPane.showMessageDialog(
                        this,
                        "Struk berhasil dikirim ke printer."
                );
            }

        } catch (PrinterException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mencetak struk: " + e.getMessage(),
                    "Kesalahan Printer",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel5 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        lblNamaAplikasi = new javax.swing.JLabel();
        lblAlamat = new javax.swing.JLabel();
        lblWa = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        lblTrx = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        lblItem = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        lblUkuran = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        lblFooter = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        lblTotalHarga = new javax.swing.JLabel();
        lblDp = new javax.swing.JLabel();
        lblSisa = new javax.swing.JLabel();
        lblTunai = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        btnCetak = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setToolTipText("");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblNamaAplikasi.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        lblNamaAplikasi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNamaAplikasi.setText("Konveksi Nganjuk");

        lblAlamat.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        lblAlamat.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAlamat.setText("Jl.Letjend Sutoyo No.16, RT.04/RW.02");

        lblWa.setFont(new java.awt.Font("Poppins Light", 0, 12)); // NOI18N
        lblWa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWa.setText("0812 3456 7890");

        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel40.setText("--------------------------------------------------------------------");

        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel41.setText("NO TRX :");

        lblTrx.setFont(new java.awt.Font("Poppins SemiBold", 0, 12)); // NOI18N
        lblTrx.setText("TRX 0001");

        jLabel43.setText("Tanggal                    :");

        lblTanggal.setText("01/12/2026");

        jLabel45.setText("Nama Pelanggan    :");

        lblNama.setText("Nadira Visa Angelina");

        jLabel47.setText("Item                          :");

        lblItem.setText("PDH");

        jLabel49.setText("Ukuran                     :");

        lblUkuran.setText("S 50, L 20, M 30");

        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel51.setText("--------------------------------------------------------------------");

        jLabel52.setText("Total Harga");

        jLabel53.setText("DP");

        jLabel54.setText("Sisa Pembayaran  ");

        jLabel55.setText("Tunai                      ");

        jLabel56.setText("Kembalian            ");

        lblStatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStatus.setText("Status Lunas");

        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel58.setText("--------------------------------------------------------------------");

        lblFooter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFooter.setText("Terimakasih atas kunjungan anda");

        jLabel60.setText(":");

        jLabel61.setText(":");

        jLabel62.setText(":");

        jLabel63.setText(":");

        jLabel64.setText(":");

        lblTotalHarga.setText("Rp. 1.600.000");

        lblDp.setText("Rp. 600.000");

        lblSisa.setText("RP. 1.000.000");

        lblTunai.setText("Rp.1.000.000");

        lblKembalian.setText("Rp. 0");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTrx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel49, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                                    .addComponent(jLabel43, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblNama, javax.swing.GroupLayout.DEFAULT_SIZE, 232, Short.MAX_VALUE)
                                            .addComponent(lblTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGap(5, 5, 5)
                                        .addComponent(lblItem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGap(4, 4, 4)
                                        .addComponent(lblUkuran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(jLabel52, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel54, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel60, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(lblTotalHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(lblDp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(lblSisa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(jLabel56, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel55, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(lblKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(lblTunai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addComponent(jLabel51, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel58, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblFooter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel40, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblWa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblNamaAplikasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNamaAplikasi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAlamat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblWa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel41)
                    .addComponent(lblTrx))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43)
                    .addComponent(lblTanggal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45)
                    .addComponent(lblNama))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel47)
                    .addComponent(lblItem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel49)
                    .addComponent(lblUkuran))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel51)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel52)
                    .addComponent(jLabel60)
                    .addComponent(lblTotalHarga))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel53)
                    .addComponent(jLabel61)
                    .addComponent(lblDp))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel54)
                    .addComponent(jLabel62)
                    .addComponent(lblSisa))
                .addGap(6, 6, 6)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55)
                    .addComponent(jLabel63)
                    .addComponent(lblTunai))
                .addGap(6, 6, 6)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel56)
                    .addComponent(jLabel64)
                    .addComponent(lblKembalian))
                .addGap(32, 32, 32)
                .addComponent(lblStatus)
                .addGap(18, 18, 18)
                .addComponent(jLabel58)
                .addGap(18, 18, 18)
                .addComponent(lblFooter)
                .addContainerGap(313, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel5);

        jLabel70.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        jLabel70.setText("Cetak Struk");

        btnCetak.setBackground(new java.awt.Color(223, 82, 127));
        btnCetak.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak");
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        btnBatal.setFont(new java.awt.Font("Poppins SemiBold", 0, 14)); // NOI18N
        btnBatal.setForeground(new java.awt.Color(223, 82, 127));
        btnBatal.setText("Batal");
        btnBatal.addActionListener(this::btnBatalActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel70, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jScrollPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 607, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        // TODO add your handling code here:
        cetakKePrinter();
    }//GEN-LAST:event_btnCetakActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                cetakStruk dialog = new cetakStruk(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCetak;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblDp;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblItem;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNamaAplikasi;
    private javax.swing.JLabel lblSisa;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTotalHarga;
    private javax.swing.JLabel lblTrx;
    private javax.swing.JLabel lblTunai;
    private javax.swing.JLabel lblUkuran;
    private javax.swing.JLabel lblWa;
    // End of variables declaration//GEN-END:variables
}
