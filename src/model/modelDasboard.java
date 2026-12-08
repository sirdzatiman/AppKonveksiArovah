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
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Sirdzat
 */
public class modelDasboard {
    private int totalPesanan, pesananSelesai, sisaHari;
    private Date deadlineTerdekat;

    public int getTotalPesanan() {
        return totalPesanan;
    }

    public int getPesananSelesai() {
        return pesananSelesai;
    }

    public int getSisaHari() {
        return sisaHari;
    }

    public Date getDeadlineTerdekat() {
        return deadlineTerdekat;
    }

    //kartu total dan selesai (stored procedure), kartu deadline (view)
    public boolean tampilRingkasan() {
        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement("CALL sp_dashboard()");
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                totalPesanan = rs.getInt("total_pesanan");
                pesananSelesai = rs.getInt("pesanan_selesai");
            }

            ps = conn.prepareStatement("SELECT deadline, DATEDIFF(deadline, CURDATE()) "
                    + "FROM view_dashboard_pesanan WHERE status_pesanan = 'proses' "
                    + "ORDER BY deadline LIMIT 1");
            rs = ps.executeQuery();
            boolean ada = rs.next();
            deadlineTerdekat = ada ? rs.getDate(1) : null;
            sisaHari = ada ? rs.getInt(2) : 0;
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan ringkasan: " + e.getMessage());
            return false;
        }
    }

    //tabel pesanan terbaru (view)
    public List<Object[]> pesananTerbaru() {
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT no_pesanan, nama_pelanggan, tanggal_pesan, deadline, status_pesanan, "
                + "status_pembayaran FROM view_dashboard_pesanan "
                + "ORDER BY tanggal_pesan DESC, no_pesanan DESC LIMIT 5";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                daftar.add(new Object[]{rs.getString(1), rs.getString(2), rs.getDate(3),
                    rs.getDate(4), rs.getString(5), rs.getString(6)});
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pesanan terbaru: " + e.getMessage());
        }

        return daftar;
    }
}


