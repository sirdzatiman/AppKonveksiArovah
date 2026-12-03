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
public class modelPesanan {
    private String idPesanan, noPesanan, idPengguna, idProfil, namaPelanggan, noWhatsapp, item, kain ,model, warna, request, ukuranS, ukuranM, ukuranL,
    ukuranXl, jumlahPesanan, totalHarga, biayaTambahan, dp, sisaPembayaran, tunai, kembalian, tanggalPesan, deadline, statusPesanan, statusPembayaran, tanggalSelesai,tanggalLunas;

    public modelPesanan() {
    }

    public modelPesanan(String idPesanan, String noPesanan, String idPengguna, String idProfil, String namaPelanggan, String noWhatsapp, String item, String kain, String model, String warna, String request, String ukuranS, String ukuranM, String ukuranL, String ukuranXl, String jumlahPesanan, String totalHarga, String biayaTambahan, String dp, String sisaPembayaran, String tunai, String kembalian, String tanggalPesan, String deadline, String statusPesanan, String statusPembayaran, String tanggalSelesai, String tanggalLunas) {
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

    public String getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(String idPesanan) {
        this.idPesanan = UUID.randomUUID().toString();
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

    public String getUkuranS() {
        return ukuranS;
    }

    public void setUkuranS(String ukuranS) {
        this.ukuranS = ukuranS;
    }

    public String getUkuranM() {
        return ukuranM;
    }

    public void setUkuranM(String ukuranM) {
        this.ukuranM = ukuranM;
    }

    public String getUkuranL() {
        return ukuranL;
    }

    public void setUkuranL(String ukuranL) {
        this.ukuranL = ukuranL;
    }

    public String getUkuranXl() {
        return ukuranXl;
    }

    public void setUkuranXl(String ukuranXl) {
        this.ukuranXl = ukuranXl;
    }

    public String getJumlahPesanan() {
        return jumlahPesanan;
    }

    public void setJumlahPesanan(String jumlahPesanan) {
        this.jumlahPesanan = jumlahPesanan;
    }

    public String getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(String totalHarga) {
        this.totalHarga = totalHarga;
    }

    public String getBiayaTambahan() {
        return biayaTambahan;
    }

    public void setBiayaTambahan(String biayaTambahan) {
        this.biayaTambahan = biayaTambahan;
    }

    public String getDp() {
        return dp;
    }

    public void setDp(String dp) {
        this.dp = dp;
    }

    public String getSisaPembayaran() {
        return sisaPembayaran;
    }

    public void setSisaPembayaran(String sisaPembayaran) {
        this.sisaPembayaran = sisaPembayaran;
    }

    public String getTunai() {
        return tunai;
    }

    public void setTunai(String tunai) {
        this.tunai = tunai;
    }

    public String getKembalian() {
        return kembalian;
    }

    public void setKembalian(String kembalian) {
        this.kembalian = kembalian;
    }

    public String getTanggalPesan() {
        return tanggalPesan;
    }

    public void setTanggalPesan(String tanggalPesan) {
        this.tanggalPesan = tanggalPesan;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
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

    public String getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(String tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    public String getTanggalLunas() {
        return tanggalLunas;
    }

    public void setTanggalLunas(String tanggalLunas) {
        this.tanggalLunas = tanggalLunas;
    }
    
    
    
    
}
