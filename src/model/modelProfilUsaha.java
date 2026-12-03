/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.UUID;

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

    public void setIdProfil(String idProfil) {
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
    
    
    
}
