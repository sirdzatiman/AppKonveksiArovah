/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.UUID;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import config.koneksi;

/**
 *
 * @author NADIRA
 */
public class modelPesanan {

    private String idPesanan, noPesanan, idPengguna, idProfil, namaPelanggan, noWhatsapp, item, kain, model, warna, request;
    private int ukuranS, ukuranM, ukuranL, ukuranXl, jumlahPesanan, totalHarga, biayaTambahan, dp, sisaPembayaran, tunai, kembalian;
    private Date tanggalPesan, deadline;
    private String statusPesanan, statusPembayaran;
    private Date tanggalSelesai, tanggalLunas;

    public modelPesanan(String idPesanan, String noPesanan, String idPengguna, String idProfil, String namaPelanggan, String noWhatsapp, String item, String kain, String model, String warna, String request, int ukuranS, int ukuranM, int ukuranL, int ukuranXl, int jumlahPesanan, int totalHarga, int biayaTambahan, int dp, int sisaPembayaran, int tunai, int kembalian, Date tanggalPesan, Date deadline, String statusPesanan, String statusPembayaran, Date tanggalSelesai, Date tanggalLunas) {
        this.idPesanan = idPesanan;
        this.noPesanan = noPesanan;
        this.idPengguna = idPengguna;
        this.idProfil = idProfil;
        this.namaPelanggan = namaPelanggan;
        this.noWhatsapp = noWhatsapp;
        this.item = item;
        this.kain = kain;
        this.model = model;
        this.warna = warna;
        this.request = request;
        this.ukuranS = ukuranS;
        this.ukuranM = ukuranM;
        this.ukuranL = ukuranL;
        this.ukuranXl = ukuranXl;
        this.jumlahPesanan = jumlahPesanan;
        this.totalHarga = totalHarga;
        this.biayaTambahan = biayaTambahan;
        this.dp = dp;
        this.sisaPembayaran = sisaPembayaran;
        this.tunai = tunai;
        this.kembalian = kembalian;
        this.tanggalPesan = tanggalPesan;
        this.deadline = deadline;
        this.statusPesanan = statusPesanan;
        this.statusPembayaran = statusPembayaran;
        this.tanggalSelesai = tanggalSelesai;
        this.tanggalLunas = tanggalLunas;
    }

    public modelPesanan() {
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan() {
        this.idPesanan = UUID.randomUUID().toString();
    }

    public void setIdPesanan(String idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getNoPesanan() {
        return noPesanan;
    }

    public void setNoPesanan(String noPesanan) {
        this.noPesanan = noPesanan;
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getIdProfil() {
        return idProfil;
    }

    public void setIdProfil(String idProfil) {
        this.idProfil = idProfil;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getNoWhatsapp() {
        return noWhatsapp;
    }

    public void setNoWhatsapp(String noWhatsapp) {
        this.noWhatsapp = noWhatsapp;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getKain() {
        return kain;
    }

    public void setKain(String kain) {
        this.kain = kain;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public int getUkuranS() {
        return ukuranS;
    }

    public void setUkuranS(int ukuranS) {
        this.ukuranS = ukuranS;
    }

    public int getUkuranM() {
        return ukuranM;
    }

    public void setUkuranM(int ukuranM) {
        this.ukuranM = ukuranM;
    }

    public int getUkuranL() {
        return ukuranL;
    }

    public void setUkuranL(int ukuranL) {
        this.ukuranL = ukuranL;
    }

    public int getUkuranXl() {
        return ukuranXl;
    }

    public void setUkuranXl(int ukuranXl) {
        this.ukuranXl = ukuranXl;
    }

    public int getJumlahPesanan() {
        return jumlahPesanan;
    }

    public void setJumlahPesanan(int jumlahPesanan) {
        this.jumlahPesanan = jumlahPesanan;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(int totalHarga) {
        this.totalHarga = totalHarga;
    }

    public int getBiayaTambahan() {
        return biayaTambahan;
    }

    public void setBiayaTambahan(int biayaTambahan) {
        this.biayaTambahan = biayaTambahan;
    }

    public int getDp() {
        return dp;
    }

    public void setDp(int dp) {
        this.dp = dp;
    }

    public int getSisaPembayaran() {
        return sisaPembayaran;
    }

    public void setSisaPembayaran(int sisaPembayaran) {
        this.sisaPembayaran = sisaPembayaran;
    }

    public int getTunai() {
        return tunai;
    }

    public void setTunai(int tunai) {
        this.tunai = tunai;
    }

    public int getKembalian() {
        return kembalian;
    }

    public void setKembalian(int kembalian) {
        this.kembalian = kembalian;
    }

    public Date getTanggalPesan() {
        return tanggalPesan;
    }

    public void setTanggalPesan(Date tanggalPesan) {
        this.tanggalPesan = tanggalPesan;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getStatusPesanan() {
        return statusPesanan;
    }

    public void setStatusPesanan(String statusPesanan) {
        this.statusPesanan = statusPesanan;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public Date getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(Date tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    public Date getTanggalLunas() {
        return tanggalLunas;
    }

    public void setTanggalLunas(Date tanggalLunas) {
        this.tanggalLunas = tanggalLunas;
    }

    //hitung jumlah dan sisa pembayaran
    public void hitung() {
        jumlahPesanan = ukuranS + ukuranM + ukuranL + ukuranXl;
        sisaPembayaran = Math.max(totalHarga + biayaTambahan - dp, 0);
        boolean lunas = (totalHarga + biayaTambahan) > 0 && sisaPembayaran == 0;
        statusPembayaran = lunas ? "lunas" : "dp";
    }

    //Tambah (stored procedure), dipanggil dari modelTransaksi
    public void tambah(Connection conn) throws SQLException {
        String sql = "{CALL sp_tambah_pesanan(?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
                + "?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement cs = conn.prepareCall(sql);
        Object[] data = {idPesanan, noPesanan, idPengguna, idProfil, namaPelanggan, noWhatsapp,
            item, kain, model, warna, request, ukuranS, ukuranM, ukuranL, ukuranXl, jumlahPesanan,
            totalHarga, biayaTambahan, dp, sisaPembayaran, tunai, kembalian, tanggalPesan, deadline,
            statusPesanan, statusPembayaran, tanggalSelesai, tanggalLunas};

        for (int i = 0; i < data.length; i++) {
            cs.setObject(i + 1, data[i]);
        }
        cs.execute();
    }

    //ubah, sisa pembayaran dihitung ulang dari riwayat pembayaran
    public boolean ubah() {
        jumlahPesanan = ukuranS + ukuranM + ukuranL + ukuranXl;
        Connection conn = null;
        try {
            conn = koneksi.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement cek = conn.prepareStatement(
                    "SELECT COUNT(*) FROM pembayaran_pesanan WHERE id_pesanan = ? AND jenis_pembayaran = 'dp'");
            cek.setString(1, idPesanan);
            ResultSet rs = cek.executeQuery();
            rs.next();
            boolean adaDp = rs.getInt(1) > 0;

            if (dp > 0 && adaDp) {
                PreparedStatement up = conn.prepareStatement(
                        "UPDATE pembayaran_pesanan SET jumlah_bayar = ? "
                        + "WHERE id_pesanan = ? AND jenis_pembayaran = 'dp'");
                up.setInt(1, dp);
                up.setString(2, idPesanan);
                up.executeUpdate();
            } else if (dp > 0) {
                PreparedStatement ins = conn.prepareStatement(
                        "INSERT INTO pembayaran_pesanan VALUES (?, ?, ?, CURDATE(), 'dp', ?)");
                ins.setString(1, UUID.randomUUID().toString());
                ins.setString(2, idPesanan);
                ins.setString(3, session.idPengguna);
                ins.setInt(4, dp);
                ins.executeUpdate();
            } else if (adaDp) {
                PreparedStatement del = conn.prepareStatement(
                        "DELETE FROM pembayaran_pesanan WHERE id_pesanan = ? AND jenis_pembayaran = 'dp'");
                del.setString(1, idPesanan);
                del.executeUpdate();
            }

            String sql = "UPDATE pesanan SET nama_pelanggan = ?, no_whatsapp = ?, item = ?, kain = ?, "
                    + "model = ?, warna = ?, request = ?, ukuran_s = ?, ukuran_m = ?, ukuran_l = ?, "
                    + "ukuran_xl = ?, jumlah_pesanan = ?, total_harga = ?, biaya_tambahan = ?, dp = ?, "
                    + "deadline = ?, status_pesanan = ?, "
                    + "tanggal_selesai = IF(? = 'selesai', IFNULL(tanggal_selesai, CURDATE()), NULL), "
                    + "sisa_pembayaran = GREATEST(IFNULL(total_harga,0) + IFNULL(biaya_tambahan,0) - "
                    + "(SELECT IFNULL(SUM(b.jumlah_bayar),0) FROM pembayaran_pesanan b "
                    + "WHERE b.id_pesanan = pesanan.id_pesanan), 0), "
                    + "status_pembayaran = IF(IFNULL(total_harga,0) + IFNULL(biaya_tambahan,0) > 0 "
                    + "AND sisa_pembayaran = 0, 'lunas', 'dp'), "
                    + "tanggal_lunas = IF(IFNULL(total_harga,0) + IFNULL(biaya_tambahan,0) > 0 "
                    + "AND sisa_pembayaran = 0, IFNULL(tanggal_lunas, CURDATE()), NULL) "
                    + "WHERE id_pesanan = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            Object[] data = {namaPelanggan, noWhatsapp, item, kain, model, warna, request,
                ukuranS, ukuranM, ukuranL, ukuranXl, jumlahPesanan, totalHarga, biayaTambahan, dp,
                deadline, statusPesanan, statusPesanan, idPesanan};
            for (int i = 0; i < data.length; i++) {
                ps.setObject(i + 1, data[i]);
            }
            boolean ok = ps.executeUpdate() > 0;

            conn.commit();
            return ok;
        } catch (SQLException e) {
            System.out.println("Gagal mengubah pesanan: " + e.getMessage());
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Gagal rollback: " + ex.getMessage());
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException ex) {
                System.out.println("Gagal mengembalikan auto-commit: " + ex.getMessage());
            }
        }
    }

    public boolean hapus() {
        Connection conn = null;
        try {
            conn = koneksi.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement delBayar = conn.prepareStatement(
                    "DELETE FROM pembayaran_pesanan WHERE id_pesanan = ?");
            delBayar.setString(1, idPesanan);
            delBayar.executeUpdate();

            PreparedStatement delPesanan = conn.prepareStatement(
                    "DELETE FROM pesanan WHERE id_pesanan = ?");
            delPesanan.setString(1, idPesanan);
            boolean ok = delPesanan.executeUpdate() > 0;

            conn.commit();
            return ok;
        } catch (SQLException e) {
            System.out.println("Gagal menghapus pesanan: " + e.getMessage());
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                System.out.println("Gagal rollback: " + ex.getMessage());
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException ex) {
                System.out.println("Gagal mengembalikan auto-commit: " + ex.getMessage());
            }
        }
    }

    public List<modelPesanan> tampilsemua(String status, String keyword) {
        List<Object> data = new ArrayList<>();
        String sql = "SELECT * FROM pesanan WHERE 1=1";

        if (!status.isEmpty()) {
            sql += " AND status_pesanan = ?";
            data.add(status);
        }

        String cari = keyword.trim();
        if (cari.toUpperCase().startsWith("PS-")) {
            //unique index
            sql += " AND no_pesanan LIKE ?";
            data.add(cari + "%");
        } else {
            //multi column fulltext, boolean mode
            String kunci = "";
            for (String kata : cari.split("[^\\p{L}\\p{N}]+")) {
                if (!kata.isEmpty()) {
                    kunci += "+" + kata + "* ";
                }
            }
            if (!kunci.isEmpty()) {
                sql += " AND MATCH(nama_pelanggan, no_pesanan) AGAINST (? IN BOOLEAN MODE)";
                data.add(kunci.trim());
            }
        }

        return ambilData(sql + " ORDER BY deadline ASC", data.toArray());
    }

    public modelPesanan cariId(String id) {
        List<modelPesanan> daftar = ambilData("SELECT * FROM pesanan WHERE id_pesanan = ?", id);
        return daftar.isEmpty() ? null : daftar.get(0);
    }

    private List<modelPesanan> ambilData(String sql, Object... data) {
        List<modelPesanan> daftar = new ArrayList<>();

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            for (int i = 0; i < data.length; i++) {
                ps.setObject(i + 1, data[i]);
            }
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelPesanan pesanan = new modelPesanan(
                        rs.getString("id_pesanan"),
                        rs.getString("no_pesanan"),
                        rs.getString("id_pengguna"),
                        rs.getString("id_profil"),
                        rs.getString("nama_pelanggan"),
                        rs.getString("no_whatsapp"),
                        rs.getString("item"),
                        rs.getString("kain"),
                        rs.getString("model"),
                        rs.getString("warna"),
                        rs.getString("request"),
                        rs.getInt("ukuran_s"),
                        rs.getInt("ukuran_m"),
                        rs.getInt("ukuran_l"),
                        rs.getInt("ukuran_xl"),
                        rs.getInt("jumlah_pesanan"),
                        rs.getInt("total_harga"),
                        rs.getInt("biaya_tambahan"),
                        rs.getInt("dp"),
                        rs.getInt("sisa_pembayaran"),
                        rs.getInt("tunai"),
                        rs.getInt("kembalian"),
                        rs.getDate("tanggal_pesan"),
                        rs.getDate("deadline"),
                        rs.getString("status_pesanan"),
                        rs.getString("status_pembayaran"),
                        rs.getDate("tanggal_selesai"),
                        rs.getDate("tanggal_lunas")
                );

                daftar.add(pesanan);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pesanan: " + e.getMessage());
        }

        return daftar;
    }

    public boolean bayar(int tunaiDiterima) {
        modelTransaksi transaksi = new modelTransaksi();
        transaksi.setIdPesanan(idPesanan);
        return transaksi.bayar(tunaiDiterima) >= 0;
    }
    
    @Override
    public String toString() {
        return noPesanan + " - " + namaPelanggan;
    }
}
