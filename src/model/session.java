/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NADIRA
 */
public class session {
    public static String idPengguna, namaPengguna, username, password, role;

    public static boolean isLogin() {
        return idPengguna != null;
    }

    public static void logout() {
        idPengguna = null;
        namaPengguna = null;
        username = null;
        password = null;
        role = null;
    }
}
