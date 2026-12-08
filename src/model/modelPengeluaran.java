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
import java.util.UUID;
/**
 *
 * @author NADIRA
 */
public class modelPengeluaran {
    private String idPengeluaran, idPengguna;
    private Date tanggal;
    private String jenisKain;
    private double jumlah;
    private String satuan, kebutuhanLain;
    private int totalHarga;

    public modelPengeluaran() {
    }

    public modelPengeluaran(String idPengeluaran, String idPengguna, Date tanggal, String jenisKain, double jumlah, String satuan, String kebutuhanLain, int totalHarga) {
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

    public String getJenisKain() {
        return jenisKain;
    }

    public void setJenisKain(String jenisKain) {
        this.jenisKain = jenisKain;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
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

    public int getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(int totalHarga) {
        this.totalHarga = totalHarga;
    }

    public boolean tambah() {
        String sql = "INSERT INTO pengeluaran "
                + "(id_pengguna, tanggal, jenis_kain, jumlah, satuan, kebutuhan_lain, total_harga, id_pengeluaran) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return simpan(sql);
    }

    //ubah
    public boolean ubah() {
        String sql = "UPDATE pengeluaran SET id_pengguna = ?, tanggal = ?, jenis_kain = ?, "
                + "jumlah = ?, satuan = ?, kebutuhan_lain = ?, total_harga = ? "
                + "WHERE id_pengeluaran = ?";
        return simpan(sql);
    }

    private boolean simpan(String sql) {
        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengguna);
            ps.setDate(2, tanggal);
            ps.setString(3, jenisKain);
            ps.setDouble(4, jumlah);
            ps.setString(5, satuan == null || satuan.isEmpty() ? null : satuan);
            ps.setString(6, kebutuhanLain);
            ps.setInt(7, totalHarga);
            ps.setString(8, idPengeluaran);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal menyimpan pengeluaran: " + e.getMessage());
            return false;
        }
    }

    //Hapus
    public boolean hapus() {
        String sql = "DELETE FROM pengeluaran WHERE id_pengeluaran = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengeluaran);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Gagal menghapus pengeluaran: " + e.getMessage());
            return false;
        }
    }

    //untuk menampilkan (view)
    public List<modelPengeluaran> tampilSemua() {
        List<modelPengeluaran> daftar = new ArrayList<>();

        String sql = "SELECT * FROM v_pengeluaran ORDER BY tanggal DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelPengeluaran pengeluaran = new modelPengeluaran(
                        rs.getString("id_pengeluaran"),
                        rs.getString("id_pengguna"),
                        rs.getDate("tanggal"),
                        rs.getString("jenis_kain"),
                        rs.getDouble("jumlah"),
                        rs.getString("satuan"),
                        rs.getString("kebutuhan_lain"),
                        rs.getInt("total_harga")
                );

                daftar.add(pengeluaran);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pengeluaran: " + e.getMessage());
        }

        return daftar;
    }
}
