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
                + "VALUES (?, ?, ?, md5(?), ?)";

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
            System.out.println("Gagal menambah pengguna: " + e.getMessage());
            return false;
        }
    }

    //ubah, password kosong berarti tidak diganti
    public boolean ubah() {
        if ("kasir".equals(role) && jumlahPengguna("owner") <= 1) {
            for (modelPengguna p : tampilSemua()) {
                if (p.getIdPengguna().equals(idPengguna) && "owner".equals(p.getRole())) {
                    return false;
                }
            }
        }
        boolean gantiPassword = password != null && !password.isEmpty();
        String sql = "UPDATE pengguna SET nama_pengguna = ?, username = ?, role = ?"
                + (gantiPassword ? ", password = md5(?)" : "")
                + " WHERE id_pengguna = ?";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, namaPengguna);
            ps.setString(2, username);
            ps.setString(3, role);

            if (gantiPassword) {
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

    //Hapus, owner terakhir tidak boleh dihapus
    public boolean hapus() {
        if ("owner".equals(role) && jumlahPengguna("owner") <= 1) {
            return false;
        }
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

    //untuk menampilkan
    public List<modelPengguna> tampilSemua() {
        List<modelPengguna> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pengguna ORDER BY nama_pengguna ASC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelPengguna pengguna = new modelPengguna(
                        rs.getString("id_pengguna"),
                        rs.getString("nama_pengguna"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                );

                daftar.add(pengguna);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pengguna: " + e.getMessage());
        }

        return daftar;
    }

    //stored function
    public int jumlahPengguna(String peran) {
        String sql = "SELECT fn_jumlah_pengguna(?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, peran);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Gagal menghitung pengguna: " + e.getMessage());
        }
        return 0;
    }

    public boolean login() {
        String sql = "SELECT * FROM pengguna WHERE username = ? AND password = md5(?)";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                session.idPengguna = rs.getString("id_pengguna");
                session.namaPengguna = rs.getString("nama_pengguna");
                session.username = rs.getString("username");
                session.role = rs.getString("role");

                return true;
            }
        } catch (SQLException e) {
            System.out.println("Gagal login: " + e.getMessage());
        }
        return false;
    }

    public void logout() {
        session.idPengguna = null;
        session.namaPengguna = null;
        session.username = null;
        session.role = null;
    }
    
    @Override
    public String toString() {
        return namaPengguna + " (" + role + ")";
    }
    
}