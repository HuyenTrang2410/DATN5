/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import ENTITY.MayTinh;
import UTILS.KetNoiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author GALAXY
 */

/**
 *
 * @author ASUS
 */
public class MayTinhDAO {
     // Lấy ID PC từ tên máy
    public int getIDPC(String tenMay) {
        String sql = "SELECT id_may FROM May_tinh1 WHERE ten_may = ?";
        try (Connection conn = KetNoiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenMay);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_may");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Lấy danh sách tất cả PC (để hiển thị lên Table)
    public List<MayTinh> getAllPC() {
        List<MayTinh> lstPC = new ArrayList<>();
        String sql = "SELECT * FROM May_tinh1";
        try (Connection conn = KetNoiDB.getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                lstPC.add(new MayTinh(
                        rs.getString("ten_may"),
                        rs.getInt("id_khu_vuc")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lstPC;
    }

    // Thêm máy tính mới
    public void addPC(MayTinh mt) {
        String sql = "INSERT INTO May_tinh1(ten_may, id_khu_vuc) VALUES (?, ?)";
        try (Connection conn = KetNoiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mt.getTen_may());
            ps.setInt(2, mt.getId_khu_vuc());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Cập nhật thông tin máy tính
    public void updatePCInfo(int id, String tenMay, int idKhuVuc) {
        String sql = "UPDATE May_tinh1 SET ten_may = ?, id_khu_vuc = ? WHERE id_may = ?";
        try (Connection conn = KetNoiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenMay);
            ps.setInt(2, idKhuVuc);
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Lấy danh sách tên các máy
    public List<String> getListPCNames() {
        List<String> lstPC = new ArrayList<>();
        String sql = "SELECT ten_may FROM May_tinh1";
        try (Connection conn = KetNoiDB.getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                lstPC.add(rs.getString("ten_may"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lstPC;
    }
// Lấy giá khu vực theo tên máy
    public int getMoney(String tenMay) {
        String sql = "SELECT gia_khu_vuc FROM Khu_vuc " +
                     "JOIN May_tinh1 ON May_tinh1.id_khu_vuc = Khu_vuc1.id_khu_vuc " +
                     "WHERE ten_may = ?";
        try (Connection conn = KetNoiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenMay);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("gia_khu_vuc");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Xóa máy tính theo ID
    public void deletePC(int id) {
        String sql = "DELETE FROM May_tinh1 WHERE id_may = ?";
        try (Connection conn = KetNoiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

