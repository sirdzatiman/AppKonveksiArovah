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
import java.util.ArrayList;
import java.util.List;
import config.koneksi;
/**
 *
 * @author NADIRA
 */
public class modelPengguna {
    private String idPengguna, namaPengguna, username, password, role;

    public modelPengguna() {
    }

    public modelPengguna(String idPengguna, String namaPengguna, String username, String password, String role) {
        this.idPengguna = idPengguna;
        this.namaPengguna = namaPengguna;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna() {
        this.idPengguna = UUID.randomUUID().toString();
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public void setNamaPengguna(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    
    public boolean tambah() {
        String sql = "INSERT INTO pengguna "
                + "(id_pengguna, nama_pengguna, username, password, role) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengguna);
            ps.setString(2, namaPengguna);
            ps.setString(3, username);
            ps.setString(4, password);
            ps.setString(5, role);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menyimpan pengguna: " + e.getMessage());
            return false;
        }
    }

    //password kosong = password lama tidak diubah
    public boolean ubah() {
        boolean ganti = password != null && !password.isEmpty();
        String sql = "UPDATE pengguna SET "
                + "nama_pengguna = ?, username = ?, role = ?"
                + (ganti ? ", password = ? " : " ")
                + "WHERE id_pengguna = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaPengguna);
            ps.setString(2, username);
            ps.setString(3, role);
            if (ganti) {
                ps.setString(4, password);
                ps.setString(5, idPengguna);
            } else {
                ps.setString(4, idPengguna);
            }

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah pengguna: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus() {
        String sql = "DELETE FROM pengguna WHERE id_pengguna = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, idPengguna);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus pengguna: " + e.getMessage());
            return false;
        }
    }

    public List<modelPengguna> tampilSemua() {
        List<modelPengguna> daftar = new ArrayList<>();

        String sql = "SELECT id_pengguna, nama_pengguna, username, role "
                + "FROM pengguna ORDER BY nama_pengguna";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelPengguna pengguna = new modelPengguna(
                        rs.getString("id_pengguna"),
                        rs.getString("nama_pengguna"),
                        rs.getString("username"),
                        null,
                        rs.getString("role")
                );

                daftar.add(pengguna);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pengguna: " + e.getMessage());
        }
        return daftar;
    }
    
}

