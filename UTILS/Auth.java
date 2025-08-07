/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTILS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


/**
 *
 * @author GALAXY
 */
public class Auth {
      public static String currentUserTenDangNhap;
    
    public static double currentUserSoDu;
     public static String currentUserVaiTro; 
    //Tạo một hàm để ktra thông tin người dùng nhập vào có trong csdl hay không
    //=> Hàm này về true hoặc false
    public static Object currentUserMatKhau;
    
    //Hàm kiểm tra thông tin đăng nhập
       public boolean login(String tenDangNhap, String matKhau) {
    String sql = "SELECT * FROM Tai_Khoan1 WHERE ten_dang_nhap = ? AND mat_khau = ?";

    try {
        Connection con = KetNoiDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, tenDangNhap);
        ps.setString(2, matKhau);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // Lưu thông tin đăng nhập vào biến tĩnh
            currentUserTenDangNhap = rs.getString("ten_dang_nhap");
            currentUserVaiTro = rs.getString("vai_tro");
            currentUserSoDu = rs.getDouble("so_du");
            return true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
           public String getVaiTro(String tenDangnhap) {
        String sql = "SELECT vai_tro FROM Tai_Khoan1 WHERE ten_dang_nhap = ?";

        try {
            Connection con = KetNoiDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenDangnhap);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("VaiTro");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
               public static double getSoDu(String tenDangNhap) {
        String sql = "SELECT so_du FROM Tai_Khoan1 WHERE ten_dang_nhap = ?";
        try {
            Connection con = KetNoiDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenDangNhap);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("so_du");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
