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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author NADIRA
 */
public class modelLaporan {
    private long totalPemasukan, totalPengeluaran;

    public long getTotalPemasukan() {
        return totalPemasukan;
    }

    public long getTotalPengeluaran() {
        return totalPengeluaran;
    }

    public long getLaba() {
        return totalPemasukan - totalPengeluaran;
    }

    //tiga kartu laporan (stored procedure)
    public boolean tampilRingkasan(int bulan, int tahun) {
        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement("CALL sp_ringkasan_laporan(?, ?)");
            isiPeriode(ps, bulan, tahun);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                totalPemasukan = rs.getLong("total_pemasukan");
                totalPengeluaran = rs.getLong("total_pengeluaran");
            }
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan ringkasan: " + e.getMessage());
            return false;
        }
    }

    //kolom pertama id_pesanan (sembunyikan di tabel)
    public List<Object[]> tabelPemasukan(int bulan, int tahun) {
        String sql = "SELECT DISTINCT id_pesanan, no_pesanan, nama_pelanggan, tanggal_pesan, deadline, "
                + "status_pesanan, status_pembayaran FROM v_laporan_pemasukan "
                + "WHERE tanggal BETWEEN ? AND ? ORDER BY tanggal_pesan";
        return ambilData(sql, bulan, tahun);
    }

    public List<Object[]> tabelPengeluaran(int bulan, int tahun) {
        String sql = "SELECT tanggal, jenis_kain, jumlah, satuan, kebutuhan_lain, total_harga "
                + "FROM v_pengeluaran WHERE tanggal BETWEEN ? AND ? ORDER BY tanggal";
        return ambilData(sql, bulan, tahun);
    }

    private void isiPeriode(PreparedStatement ps, int bulan, int tahun) throws SQLException {
        LocalDate awal = LocalDate.of(tahun, bulan, 1);
        ps.setDate(1, Date.valueOf(awal));
        ps.setDate(2, Date.valueOf(awal.withDayOfMonth(awal.lengthOfMonth())));
    }

    private List<Object[]> ambilData(String sql, int bulan, int tahun) {
        List<Object[]> daftar = new ArrayList<>();

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            isiPeriode(ps, bulan, tahun);
            ResultSet rs = ps.executeQuery();
            int kolom = rs.getMetaData().getColumnCount();

            while (rs.next()) {
                Object[] baris = new Object[kolom];
                for (int i = 0; i < kolom; i++) {
                    baris[i] = rs.getObject(i + 1);
                }
                daftar.add(baris);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan laporan: " + e.getMessage());
        }

        return daftar;
    }
}
