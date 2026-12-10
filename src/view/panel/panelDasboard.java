/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.panel;
import komponen.komponenCustom;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.modelDasboard;
import model.session;
/**
 *
 * @author Sirdzat
 */
public class panelDasboard extends javax.swing.JPanel {

    /**
     * Creates new form panelDasboard
     */
    public panelDasboard() {
        initComponents();
        komponenCustom.panelLengkungGaris(jPanel4);
        komponenCustom.panelLengkungGaris(jPanel7);
        komponenCustom.panelLengkungGaris(jPanel8);
        komponenCustom.panelLengkungGaris(jPanel6); 
        
        komponenCustom.panelLengkungGaris(jPanel6);
        siapkanTabel();   // <- tambah
    }
     private static final String[] KOLOM = {"No", "No. Pesanan", "Nama Pelanggan", "Tanggal",
        "Deadline", "Status", "Pembayaran"};
    private DefaultTableModel modelTabel;
    private final SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", new Locale("id", "ID"));

    private void siapkanTabel() {
        modelTabel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPesananTerbaru.setModel(modelTabel);
        tblPesananTerbaru.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPesananTerbaru.getTableHeader().setReorderingAllowed(false);
        tblPesananTerbaru.setRowHeight(42);
        tblPesananTerbaru.setShowGrid(false);
        tblPesananTerbaru.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tblPesananTerbaru.setFont(new java.awt.Font("Poppins", 0, 14));
        tblPesananTerbaru.setSelectionBackground(new java.awt.Color(252, 228, 236));
        tblPesananTerbaru.setSelectionForeground(java.awt.Color.BLACK);
        tblPesananTerbaru.setFillsViewportHeight(true);
        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 185, 195)));

        javax.swing.table.JTableHeader header = tblPesananTerbaru.getTableHeader();
        header.setFont(new java.awt.Font("Poppins SemiBold", 0, 14));
        header.setBackground(new java.awt.Color(252, 228, 236));
        header.setPreferredSize(new java.awt.Dimension(header.getPreferredSize().width, 42));
        if (header.getDefaultRenderer() instanceof javax.swing.table.DefaultTableCellRenderer) {
            ((javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer())
                    .setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        }

        javax.swing.table.DefaultTableCellRenderer tengah = new javax.swing.table.DefaultTableCellRenderer();
        tengah.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        for (int i = 3; i < KOLOM.length; i++) {
            tblPesananTerbaru.getColumnModel().getColumn(i).setCellRenderer(tengah);
        }
        tblPesananTerbaru.getColumnModel().getColumn(0).setCellRenderer(tengah);
        tblPesananTerbaru.getColumnModel().getColumn(0).setMaxWidth(50);

        // data dimuat ulang setiap panel tampil (mis. setelah ada transaksi baru)
        addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0 && isShowing()) {
                muat();
            }
        });
    }

    public void muat() {
        String role = session.role;
        if (role == null || role.isEmpty()){
            lblSelamatDatang.setText("Selamat datang!");
        } else {
            lblSelamatDatang.setText("Selamat datang, "+ role.substring(0, 1).toUpperCase()+ role.substring(1)+ "!" );
        }
        modelDasboard d = new modelDasboard();
        if (!d.tampilRingkasan()) {
            return;
        }
        lblTotalPesanan.setText(String.valueOf(d.getTotalPesanan()));
        lblPesananSelesai.setText(String.valueOf(d.getPesananSelesai()));

        if (d.getDeadlineTerdekat() == null) {
            lblDeadlineTerdekat.setText("-");
            lblSisaHari.setText("Tidak ada deadline");
        } else {
            int sisa = d.getSisaHari();
            lblDeadlineTerdekat.setText(new SimpleDateFormat("dd-MM-yyyy").format(d.getDeadlineTerdekat()));
            lblSisaHari.setText(sisa > 0 ? "Tersisa " + sisa + " hari"
                    : sisa == 0 ? "Hari ini" : "Terlambat " + (-sisa) + " hari");
        }

        modelTabel.setRowCount(0);
        List<Object[]> daftar = d.pesananTerbaru();
        for (int i = 0; i < daftar.size(); i++) {
            Object[] r = daftar.get(i);
            modelTabel.addRow(new Object[]{
                i + 1,
                r[0],
                r[1],
                format.format((java.util.Date) r[2]),
                format.format((java.util.Date) r[3]),
                "selesai".equals(r[4]) ? "Selesai" : "Proses",
                "lunas".equals(r[5]) ? "Lunas" : "DP"
            });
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
        lblSelamatDatang = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblTotalPesanan = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblPesananSelesai = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        lblDeadlineTerdekat = new javax.swing.JLabel();
        lblSisaHari = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPesananTerbaru = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 18, 20));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(966, 91));

        jLabel1.setFont(new java.awt.Font("Poppins SemiBold", 0, 24)); // NOI18N
        jLabel1.setText("Dashboard");

        lblSelamatDatang.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        lblSelamatDatang.setText("Selamat datang, Owner!");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(lblSelamatDatang))
                .addContainerGap(769, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSelamatDatang)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel3.setMinimumSize(new java.awt.Dimension(100, 130));
        jPanel3.setPreferredSize(new java.awt.Dimension(966, 130));
        jPanel3.setLayout(new java.awt.GridLayout(1, 1, 20, 20));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/total pesanan.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel4.setText("Total Pesanan");

        lblTotalPesanan.setFont(new java.awt.Font("Poppins SemiBold", 0, 32)); // NOI18N
        lblTotalPesanan.setText("0");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTotalPesanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalPesanan)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel4);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/pesanan selesai.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel7.setText("Pesanan Selesai");

        lblPesananSelesai.setFont(new java.awt.Font("Poppins SemiBold", 0, 32)); // NOI18N
        lblPesananSelesai.setText("0");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPesananSelesai, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPesananSelesai)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel7);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/total pesanan.png"))); // NOI18N

        jLabel10.setFont(new java.awt.Font("Poppins SemiBold", 0, 16)); // NOI18N
        jLabel10.setText("Deadline Terdekat");

        lblDeadlineTerdekat.setFont(new java.awt.Font("Poppins SemiBold", 0, 28)); // NOI18N
        lblDeadlineTerdekat.setText("12-05-2026");

        lblSisaHari.setFont(new java.awt.Font("Poppins Medium", 0, 14)); // NOI18N
        lblSisaHari.setText("Tersisa 2 hari");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblDeadlineTerdekat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(lblSisaHari))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDeadlineTerdekat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSisaHari)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel8);

        jPanel2.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 0, 0, 0));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setOpaque(false);
        jPanel9.setPreferredSize(new java.awt.Dimension(926, 80));

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icon pesanan terbaru.png"))); // NOI18N

        jLabel13.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel13.setText("Daftar Pesanan Terbaru ");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addContainerGap(611, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, 74, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel6.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 12, 20, 12));
        jPanel10.setLayout(new java.awt.BorderLayout());

        tblPesananTerbaru.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblPesananTerbaru);

        jPanel10.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDeadlineTerdekat;
    private javax.swing.JLabel lblPesananSelesai;
    private javax.swing.JLabel lblSelamatDatang;
    private javax.swing.JLabel lblSisaHari;
    private javax.swing.JLabel lblTotalPesanan;
    private javax.swing.JTable tblPesananTerbaru;
    // End of variables declaration//GEN-END:variables
}
