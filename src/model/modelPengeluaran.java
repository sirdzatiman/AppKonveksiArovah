/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.*;
import java.util.*;
import config.koneksi;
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

   public void setIdPengeluaran() {
    this.idPengeluaran = UUID.randomUUID().toString();
   }
   public void setIdPengeluaran(String idPengeluaran) {
        this.idPengeluaran = idPengeluaran;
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

    // INSERT DATA PENGELUARAN
 public boolean tambah(){
        String sql = "INSERT INTO pengeluaran "
                + "(id_pengeluaran, id_pengguna, tanggal, jenis_kain, jumlah, satuan, kebutuhan_lain, total_harga) "
                + "VALUES (?,?,?,?,?,?,?,?)";
          if (idPengeluaran == null || idPengeluaran.isEmpty()) {
         idPengeluaran = UUID.randomUUID().toString();
     }

        try{
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengeluaran);
            ps.setString(2, idPengguna);
            ps.setString(3, tanggal);
            ps.setString(4, jenisKain);
            ps.setString(5, jumlah);
            ps.setString(6, satuan);
            ps.setString(7, kebutuhanLain);
            ps.setString(8, totalHarga);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menyimpan pengeluaran: " + e.getMessage());
            return false;
        }
    }
     public boolean hapus(){
        String sql = "DELETE FROM pengeluaran WHERE id_pengeluaran = ?";

        try{
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengeluaran);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus pengeluaran: " + e.getMessage());
            return false;
        }
     }
         // UPDATE DATA PENGELUARAN
    public boolean ubah(){
        String sql = "UPDATE pengeluaran SET "
                + "jenis_kain = ?, jumlah = ?, satuan = ?, kebutuhan_lain = ?, total_harga = ? "
                + "WHERE id_pengeluaran = ?";

        try{
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, jenisKain);
            ps.setString(2, jumlah);
            ps.setString(3, satuan);
            ps.setString(4, kebutuhanLain);
            ps.setString(5, totalHarga);
            ps.setString(6, idPengeluaran);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah pengeluaran: " + e.getMessage());
            return false;
        }
    }
    
     // View
   public List<modelPengeluaran> tampilSemua(){
        List<modelPengeluaran> daftar = new ArrayList<>();

        String sql = "SELECT * FROM v_pengeluaran ORDER BY tanggal DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                modelPengeluaran pengeluaran = new modelPengeluaran(
                rs.getString("id_pengeluaran"),
                rs.getString("id_pengguna"),
                rs.getString("tanggal"),
                rs.getString("jenis_kain"),
                rs.getString("jumlah"),
                rs.getString("satuan"),
                rs.getString("kebutuhan_lain"),
                rs.getString("total_harga")
                );

                daftar.add(pengeluaran);
            }
        } catch (SQLException e){
            System.out.println("Gagal menampilkan pengeluaran: " + e.getMessage());
        }
        return daftar;
    }
}
