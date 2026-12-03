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
public class modelPengeluaran {
    private String idPengeluaran, idPengguna, tanggal, jenisKain, jumlah, satuan, kebutuhanLain, totalHarga;

    public modelPengeluaran() {
    }

    public modelPengeluaran(String idPengeluaran, String idPengguna, String tanggal, String jenisKain, String jumlah, String satuan, String kebutuhanLain, String totalHarga) {
        this.idPengeluaran = idPengeluaran;
        this.idPengguna = idPengguna;
        this.tanggal = tanggal;
        this.jenisKain = jenisKain;
        this.jumlah = jumlah;
        this.satuan = satuan;
        this.kebutuhanLain = kebutuhanLain;
        this.totalHarga = totalHarga;
    }

    public String getIdPengeluaran() {
        return idPengeluaran;
    }

    public void setIdPengeluaran(String idPengeluaran) {
        this.idPengeluaran = UUID.randomUUID().toString();
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getJenisKain() {
        return jenisKain;
    }

    public void setJenisKain(String jenisKain) {
        this.jenisKain = jenisKain;
    }

    public String getJumlah() {
        return jumlah;
    }

    public void setJumlah(String jumlah) {
        this.jumlah = jumlah;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public String getKebutuhanLain() {
        return kebutuhanLain;
    }

    public void setKebutuhanLain(String kebutuhanLain) {
        this.kebutuhanLain = kebutuhanLain;
    }

    public String getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(String totalHarga) {
        this.totalHarga = totalHarga;
    }
    
    
    
}
