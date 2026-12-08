/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.UUID;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import config.koneksi;

/**
 *
 * @author NADIRA
 */
public class modelProfilUsaha {

    private String idProfil, namaAplikasi, alamat, noTelepon, logo, footerStruk;

    public modelProfilUsaha() {
    }

    public modelProfilUsaha(String idProfil, String namaAplikasi, String alamat, String noTelepon, String logo, String footerStruk) {
        this.idProfil = idProfil;
        this.namaAplikasi = namaAplikasi;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
        this.logo = logo;
        this.footerStruk = footerStruk;
    }

    public String getIdProfil() {
        return idProfil;
    }

    public void setIdProfil() {
        this.idProfil = UUID.randomUUID().toString();
    }

    public String getNamaAplikasi() {
        return namaAplikasi;
    }

    public void setNamaAplikasi(String namaAplikasi) {
        this.namaAplikasi = namaAplikasi;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getFooterStruk() {
        return footerStruk;
    }

    public void setFooterStruk(String footerStruk) {
        this.footerStruk = footerStruk;
    }

    public modelProfilUsaha tampil() {
        String sql = "SELECT * FROM v_profil_usaha LIMIT 1";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new modelProfilUsaha(
                        rs.getString("id_profil"),
                        rs.getString("nama_aplikasi"),
                        rs.getString("alamat"),
                        rs.getString("no_telepon"),
                        rs.getString("logo"),
                        rs.getString("footer_struk")
                );
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan profil: " + e.getMessage());
        }
        return null;
    }

    //ubah
    public boolean ubah() {
        String sql = "UPDATE profil_usaha SET nama_aplikasi = ?, alamat = ?, "
                + "no_telepon = ?, logo = ?, footer_struk = ? WHERE id_profil = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaAplikasi);
            ps.setString(2, alamat);
            ps.setString(3, noTelepon);
            ps.setString(4, logo);
            ps.setString(5, footerStruk);
            ps.setString(6, idProfil);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal mengubah profil: " + e.getMessage());
            return false;
        }
    }
}


    
    

