/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;

import komponen.komponenCustom;
import model.modelProfilUsaha;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;

/**
 *
 * @author Sirdzat
 */
public class panelProfil extends javax.swing.JPanel {

    private modelProfilUsaha dataProfil;
    private File logoDipilih;
    private String lokasiLogo;

    /**
     * Creates new form panelProfil
     */
    public panelProfil() {
        initComponents();
        talamat.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));
        tcatatan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));

        talamat.setLineWrap(true);
        talamat.setWrapStyleWord(true);
        tcatatan.setLineWrap(true);
        tcatatan.setWrapStyleWord(true);

        komponenCustom.panelLengkungGaris(pnlLogo);
        komponenCustom.panelLengkungGaris(pnlNama);
        komponenCustom.panelLengkungGaris(palamat);
        komponenCustom.lengkung(tnama, ttelpon, btnlogo);
        komponenCustom.lengkungTextArea(talamat, tcatatan);
        komponenCustom.tombolPink(btnsimpan);
        komponenCustom.panelLengkungGaris(palamat);
        muatProfil();
    }

    private void muatProfil() {

        dataProfil = new modelProfilUsaha().tampil();

        if (dataProfil != null) {

            tnama.setText(dataProfil.getNamaAplikasi());
            talamat.setText(dataProfil.getAlamat());
            ttelpon.setText(dataProfil.getNoTelepon());
            tcatatan.setText(dataProfil.getFooterStruk());

            lokasiLogo = dataProfil.getLogo();

            if (lokasiLogo != null && !lokasiLogo.isEmpty()) {
                tampilkanLogo(lokasiLogo);
            }

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Data profil usaha tidak ditemukan!"
            );
        }
    }

    private void pilihLogo() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Pilih Logo Aplikasi");

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Gambar PNG / JPG",
                        "png", "jpg", "jpeg"
                )
        );

        chooser.setAcceptAllFileFilterUsed(false);

        int hasil = chooser.showOpenDialog(this);

        if (hasil == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            String nama = file.getName().toLowerCase();

            if (!nama.endsWith(".png")
                    && !nama.endsWith(".jpg")
                    && !nama.endsWith(".jpeg")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Format logo harus PNG atau JPG!"
                );
                return;
            }

            if (file.length() > 2 * 1024 * 1024) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ukuran logo maksimal 2 MB!"
                );
                return;
            }

            logoDipilih = file;

            tampilkanLogo(file.getAbsolutePath());
        }
    }

    private void tampilkanLogo(String path) {

        ImageIcon icon = new ImageIcon(path);

        int lebar = jLabel5.getWidth();
        int tinggi = jLabel5.getHeight();

        if (lebar <= 0) {
            lebar = 130;
        }

        if (tinggi <= 0) {
            tinggi = 130;
        }

        Image gambar = icon.getImage().getScaledInstance(
                lebar,
                tinggi,
                Image.SCALE_SMOOTH
        );

        jLabel5.setText("");
        jLabel5.setIcon(new ImageIcon(gambar));

        jLabel5.revalidate();
        jLabel5.repaint();
    }

    private void simpanProfil() {

        // Mengambil data dari form
        String nama = tnama.getText().trim();
        String alamat = talamat.getText().trim();
        String telepon = ttelpon.getText().trim();
        String footer = tcatatan.getText().trim();

        // Mengambil data profil dari database
        dataProfil = new modelProfilUsaha().tampil();

        if (dataProfil == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Data profil tidak ditemukan!"
            );
            return;
        }

        // Memasukkan data ke model
        dataProfil.setNamaAplikasi(nama);
        dataProfil.setAlamat(alamat);
        dataProfil.setNoTelepon(telepon);
        dataProfil.setFooterStruk(footer);

        // Validasi data
        String pesan = dataProfil.validasi();

        if (pesan != null) {
            JOptionPane.showMessageDialog(
                    this,
                    pesan,
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Menyimpan logo baru jika dipilih
        if (logoDipilih != null) {

            if (!dataProfil.simpanLogo(logoDipilih)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menyimpan logo!"
                );
                return;
            }

            lokasiLogo = dataProfil.getLogo();
        }

        // Menyimpan perubahan ke database
        if (dataProfil.ubah()) {

            logoDipilih = null;

            // Memperbarui logo sidebar
            java.awt.Window window
                    = javax.swing.SwingUtilities.getWindowAncestor(this);

            if (window instanceof view.frameMain) {
                ((view.frameMain) window).muatLogoSidebar();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Profil aplikasi berhasil diperbarui!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal memperbarui profil aplikasi!",
                    "Gagal",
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        btnsimpan = new javax.swing.JButton();
        pnlLogo = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        btnlogo = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        pnlNama = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        tnama = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        ttelpon = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        tcatat = new javax.swing.JScrollPane();
        tcatatan = new javax.swing.JTextArea();
        palamat = new javax.swing.JPanel();
        jAlamat = new javax.swing.JScrollPane();
        talamat = new javax.swing.JTextArea();

        setBackground(new java.awt.Color(252, 244, 246));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 18, 20));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(252, 244, 246));
        jPanel1.setPreferredSize(new java.awt.Dimension(966, 91));

        jLabel1.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel1.setText("Profil Aplikasi");

        jLabel2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jLabel2.setText("Kelola informasi usaha dan tampilan aplikasi");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addContainerGap(662, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel7.setBackground(new java.awt.Color(252, 244, 246));
        jPanel7.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(252, 244, 246));

        btnsimpan.setBackground(new java.awt.Color(255, 82, 125));
        btnsimpan.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnsimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnsimpan.setText("Simpan Perubahan");
        btnsimpan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnsimpan.setPreferredSize(new java.awt.Dimension(188, 50));
        btnsimpan.addActionListener(this::btnsimpanActionPerformed);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(755, Short.MAX_VALUE)
                .addComponent(btnsimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(btnsimpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        jPanel7.add(jPanel8, java.awt.BorderLayout.PAGE_END);

        pnlLogo.setBackground(new java.awt.Color(255, 255, 255));
        pnlLogo.setPreferredSize(new java.awt.Dimension(320, 542));
        pnlLogo.setLayout(new java.awt.BorderLayout());

        jLabel3.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel3.setText("Logo Aplikasi");
        jLabel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 1, 1));
        jLabel3.setPreferredSize(new java.awt.Dimension(143, 50));
        pnlLogo.add(jLabel3, java.awt.BorderLayout.NORTH);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(320, 50));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 320, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        pnlLogo.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));

        jPanel12.setPreferredSize(new java.awt.Dimension(141, 152));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo sidebar.png"))); // NOI18N

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
        );

        btnlogo.setFont(new java.awt.Font("Poppins", 1, 16)); // NOI18N
        btnlogo.setText("Pilih Logo");
        btnlogo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnlogo.setPreferredSize(new java.awt.Dimension(123, 52));
        btnlogo.addActionListener(this::btnlogoActionPerformed);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(82, 82, 82)
                .addComponent(btnlogo, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
                .addGap(82, 82, 82))
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addGap(83, 83, 83)
                    .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, 153, Short.MAX_VALUE)
                    .addGap(84, 84, 84)))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(261, Short.MAX_VALUE)
                .addComponent(btnlogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addGap(87, 87, 87)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(80, Short.MAX_VALUE)))
        );

        jLabel6.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel6.setText("PNG/JPG (maks.2MB)");
        jLabel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 1));

        jLabel4.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabel4.setText("Format : ");
        jLabel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 20, 1, 1));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        pnlLogo.add(jPanel3, java.awt.BorderLayout.CENTER);

        jPanel7.add(pnlLogo, java.awt.BorderLayout.LINE_START);

        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setOpaque(false);
        jPanel6.setPreferredSize(new java.awt.Dimension(15, 542));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 15, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 542, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel6, java.awt.BorderLayout.LINE_START);

        pnlNama.setBackground(new java.awt.Color(255, 255, 255));
        pnlNama.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 20, 20));

        jLabel8.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel8.setText("Nama Aplikasi");
        jLabel8.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));

        tnama.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        tnama.setText("Konveksi Arovah");
        tnama.setPreferredSize(new java.awt.Dimension(465, 37));
        tnama.addActionListener(this::tnamaActionPerformed);

        jLabel9.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel9.setText("Alamat");
        jLabel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));

        jLabel10.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel10.setText("NO.Telepon");
        jLabel10.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));

        ttelpon.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        ttelpon.setText("082146282076");

        jLabel11.setFont(new java.awt.Font("Poppins SemiBold", 0, 20)); // NOI18N
        jLabel11.setText("Catatan/Footer Struk");
        jLabel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 5, 1, 1));

        tcatatan.setColumns(20);
        tcatatan.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        tcatatan.setRows(5);
        tcatatan.setText("Terimakasih Atas Kunjungan Anda!\nSilahkan Datang Kembali");
        tcatat.setViewportView(tcatatan);

        palamat.setBackground(new java.awt.Color(255, 255, 255));

        jAlamat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));

        talamat.setColumns(20);
        talamat.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        talamat.setRows(5);
        talamat.setText("Jl.Legend Sutoyo No.16,RT.04/RW02,Ngelan,\nKec.Loceret,Kab.Nganjuk\n");
        talamat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));
        jAlamat.setViewportView(talamat);

        javax.swing.GroupLayout palamatLayout = new javax.swing.GroupLayout(palamat);
        palamat.setLayout(palamatLayout);
        palamatLayout.setHorizontalGroup(
            palamatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(palamatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(palamatLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, 563, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        palamatLayout.setVerticalGroup(
            palamatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 157, Short.MAX_VALUE)
            .addGroup(palamatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, palamatLayout.createSequentialGroup()
                    .addContainerGap(11, Short.MAX_VALUE)
                    .addComponent(jAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(11, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout pnlNamaLayout = new javax.swing.GroupLayout(pnlNama);
        pnlNama.setLayout(pnlNamaLayout);
        pnlNamaLayout.setHorizontalGroup(
            pnlNamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNamaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlNamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlNamaLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlNamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(tnama, javax.swing.GroupLayout.DEFAULT_SIZE, 575, Short.MAX_VALUE)
                    .addComponent(ttelpon, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tcatat, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(palamat, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlNamaLayout.setVerticalGroup(
            pnlNamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNamaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(tnama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(palamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ttelpon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tcatat, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel5.add(pnlNama, java.awt.BorderLayout.CENTER);

        jPanel7.add(jPanel5, java.awt.BorderLayout.CENTER);

        add(jPanel7, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tnamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tnamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tnamaActionPerformed

    private void btnsimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsimpanActionPerformed
        // TODO add your handling code here:
        simpanProfil();
    }//GEN-LAST:event_btnsimpanActionPerformed

    private void btnlogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoActionPerformed
        // TODO add your handling code here:
        pilihLogo();
    }//GEN-LAST:event_btnlogoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnlogo;
    private javax.swing.JButton btnsimpan;
    private javax.swing.JScrollPane jAlamat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel palamat;
    private javax.swing.JPanel pnlLogo;
    private javax.swing.JPanel pnlNama;
    private javax.swing.JTextArea talamat;
    private javax.swing.JScrollPane tcatat;
    private javax.swing.JTextArea tcatatan;
    private javax.swing.JTextField tnama;
    private javax.swing.JTextField ttelpon;
    // End of variables declaration//GEN-END:variables
}
