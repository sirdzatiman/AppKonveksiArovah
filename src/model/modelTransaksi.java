/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Date;
import java.sql.Statement;
import java.util.UUID;

/**
 *
 * @author NADIRA
 */
public class modelTransaksi {

    private String idPembayaran, idPesanan, idPengguna;
    private Date tanggal;
    private String jenisPembayaran;
    private int jumlahBayar;

    public modelTransaksi(String idPembayaran, String idPesanan, String idPengguna, Date tanggal, String jenisPembayaran, int jumlahBayar) {
        this.idPembayaran = idPembayaran;
        this.idPesanan = idPesanan;
        this.idPengguna = idPengguna;
        this.tanggal = tanggal;
        this.jenisPembayaran = jenisPembayaran;
        this.jumlahBayar = jumlahBayar;
    }

    public modelTransaksi() {
    }

    public String getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran() {
        this.idPembayaran = UUID.randomUUID().toString();
    }

    public void setIdPembayaran(String idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(String idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getJenisPembayaran() {
        return jenisPembayaran;
    }

    public void setJenisPembayaran(String jenisPembayaran) {
        this.jenisPembayaran = jenisPembayaran;
    }

    public int getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(int jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    //Simpan pesanan baru (table lock, transaction, stored function)
    public boolean simpanPesanan(modelPesanan pesanan) {
        pesanan.setIdPesanan();
        pesanan.setStatusPesanan("proses");
        pesanan.hitung();

        idPesanan = pesanan.getIdPesanan();
        jumlahBayar = pesanan.getDp();
        jenisPembayaran = "dp";

        try {
            Connection conn = koneksi.getConnection();
            Statement st = conn.createStatement();
            conn.setAutoCommit(false); //START TRANSACTION

            try {
                st.execute("LOCK TABLES pesanan WRITE, pembayaran_pesanan WRITE");

                ResultSet rs = st.executeQuery("SELECT fn_no_pesanan()");
                rs.next();
                pesanan.setNoPesanan(rs.getString(1));

                pesanan.tambah(conn);
                if (jumlahBayar > 0) {
                    tambahPembayaran(conn);
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                st.execute("UNLOCK TABLES");
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menyimpan pesanan: " + e.getMessage());
            return false;
        }
    }

    //Bayar cicilan / pelunasan, hasil: kembalian, atau -1 jika gagal
    // Bayar cicilan / pelunasan
// Mengembalikan kembalian atau -1 jika pembayaran gagal
    public int bayar(int tunai) {

        // Validasi data awal
        if (idPesanan == null || idPesanan.trim().isEmpty()) {
            System.out.println("ID pesanan tidak ditemukan.");
            return -1;
        }

        if (session.idPengguna == null
                || session.idPengguna.trim().isEmpty()) {
            System.out.println("ID pengguna belum tersedia.");
            return -1;
        }

        if (tunai <= 0) {
            System.out.println("Nominal tunai tidak valid.");
            return -1;
        }

        Connection conn = null;
        boolean autoCommitAwal = true;

        try {

            conn = koneksi.getConnection();

            autoCommitAwal = conn.getAutoCommit();
            conn.setAutoCommit(false);

            try {

                // Ambil sisa pembayaran dan kunci data pesanan
                int sisa;

                String sql = "SELECT sisa_pembayaran "
                        + "FROM pesanan "
                        + "WHERE id_pesanan = ? FOR UPDATE";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, idPesanan);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException("Pesanan tidak ditemukan.");
                        }

                        sisa = rs.getInt("sisa_pembayaran");
                    }
                }

                if (sisa <= 0) {
                    throw new SQLException("Pesanan sudah lunas.");
                }

                // Identitas pembayaran
                idPengguna = session.idPengguna;
                tanggal = new Date(System.currentTimeMillis());

                // Perhitungan pembayaran
                jumlahBayar = Math.min(tunai, sisa);

                jenisPembayaran = jumlahBayar == sisa
                        ? "pelunasan" : "cicilan";

                int sisaBaru = sisa - jumlahBayar;
                int uangKembalian = tunai - jumlahBayar;

                // Simpan riwayat pembayaran
                tambahPembayaran(conn);

                // Update data pesanan
                String update = "UPDATE pesanan SET "
                        + "sisa_pembayaran = ?, "
                        + "tunai = ?, "
                        + "kembalian = ?, "
                        + "status_pembayaran = ?, "
                        + "tanggal_lunas = ? "
                        + "WHERE id_pesanan = ?";

                try (PreparedStatement ps = conn.prepareStatement(update)) {

                    ps.setInt(1, sisaBaru);
                    ps.setInt(2, tunai);
                    ps.setInt(3, uangKembalian);

                    ps.setString(4,
                            sisaBaru == 0 ? "lunas" : "dp");

                    ps.setDate(5,
                            sisaBaru == 0 ? tanggal : null);

                    ps.setString(6, idPesanan);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException(
                                "Gagal memperbarui data pesanan.");
                    }
                }

                // Simpan transaksi
                conn.commit();

                System.out.println("Pembayaran berhasil.");
                System.out.println("ID Pengguna: " + idPengguna);
                System.out.println("Jumlah Bayar: " + jumlahBayar);
                System.out.println("Sisa Pembayaran: " + sisaBaru);
                System.out.println("Kembalian: " + uangKembalian);

                return uangKembalian;

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Gagal melakukan pembayaran: " + e.getMessage()
            );

            return -1;

        } finally {

            if (conn != null) {
                try {
                    conn.setAutoCommit(autoCommitAwal);
                } catch (SQLException e) {
                    System.out.println(
                            "Gagal mengatur AutoCommit: " + e.getMessage()
                    );
                }
            }
        }
    }

    //Hapus pesanan beserta pembayarannya (transaction)
    public boolean hapusPesanan(String id) {
        try {
            Connection conn = koneksi.getConnection();
            conn.setAutoCommit(false);

            try {
                PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM pembayaran_pesanan WHERE id_pesanan = ?");
                ps.setString(1, id);
                ps.executeUpdate();

                ps = conn.prepareStatement("DELETE FROM pesanan WHERE id_pesanan = ?");
                ps.setString(1, id);
                boolean berhasil = ps.executeUpdate() > 0;

                conn.commit();
                return berhasil;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menghapus pesanan: " + e.getMessage());
            return false;
        }
    }

    private void tambahPembayaran(Connection conn) throws SQLException {
        setIdPembayaran();
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO pembayaran_pesanan VALUES (?, ?, ?, ?, ?, ?)");

        ps.setString(1, idPembayaran);
        ps.setString(2, idPesanan);
        ps.setString(3, idPengguna);
        ps.setDate(4, tanggal);
        ps.setString(5, jenisPembayaran);
        ps.setInt(6, jumlahBayar);
        ps.executeUpdate();
    }
    
    @Override
    public String toString() {
        return "Pembayaran " + jenisPembayaran + " - Rp " + jumlahBayar;
    }
}
