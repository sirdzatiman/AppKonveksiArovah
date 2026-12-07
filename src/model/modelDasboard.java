/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author Sirdzat
 */
public class modelDasboard {

    private int totalPesanan;
    private int pesananSelesai;
    private String deadlineTerdekat;

    public modelDasboard() {
    }

    public modelDasboard(int totalPesanan, int pesananSelesai, String deadlineTerdekat) {
        this.totalPesanan = totalPesanan;
        this.pesananSelesai = pesananSelesai;
        this.deadlineTerdekat = deadlineTerdekat;
    }
    public int getTotalPesanan() {
        return totalPesanan;
    }

    public void setTotalPesanan(int totalPesanan) {
        this.totalPesanan = totalPesanan;
    }

    public int getPesananSelesai() {
        return pesananSelesai;
    }

    public void setPesananSelesai(int pesananSelesai) {
        this.pesananSelesai = pesananSelesai;
    }

    public String getDeadlineTerdekat() {
        return deadlineTerdekat;
    }

    public void setDeadlineTerdekat(String deadlineTerdekat) {
        this.deadlineTerdekat = deadlineTerdekat;
    }
    
     public boolean tampilDashboard() {

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM pesanan) "
                + "AS total_pesanan, "
                + "(SELECT COUNT(*) FROM pesanan "
                + "WHERE status_pesanan = 'selesai') "
                + "AS pesanan_selesai, "
                + "(SELECT MIN(deadline) FROM pesanan "
                + "WHERE status_pesanan = 'proses' "
                + "AND deadline >= CURDATE()) "
                + "AS deadline_terdekat";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                setTotalPesanan(
                    rs.getInt("total_pesanan")
                );

                setPesananSelesai(
                    rs.getInt("pesanan_selesai")
                );

                setDeadlineTerdekat(
                    rs.getString("deadline_terdekat")
                );

                return true;
            }

        } catch (SQLException e) {
            System.out.println(
                "Gagal menampilkan dashboard: "
                + e.getMessage()
            );
        }

        return false;
    }
}

