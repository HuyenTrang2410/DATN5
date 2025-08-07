/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import UTILS.KetNoiDB;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import ENTITY.KhuVuc;
/**
 *
 * @author GALAXY
 */
public class KhuVucDAO {
    public void deleteKhuVucPC (int idKhuVuc){
        String sql = "DELETE FROM Khu_vuc1 WHERE id_khu_vuc = ?";
        try (Connection conn = KetNoiDB.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, idKhuVuc);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e);
            e.printStackTrace();
        }
    } 
    public int getIDKhuVuc(String tenKhuVuc){
        int ID = 0;
        String sqlCommand = "select id_khu_vuc from Khu_vuc1 where ten_khu_vuc = ?";
        try(Connection conn = KetNoiDB.getConnection()){
            PreparedStatement ppStm = conn.prepareStatement(sqlCommand);
            ppStm.setString(1, tenKhuVuc);
            ResultSet rs = ppStm.executeQuery();
            if (rs.next()){
                ID = rs.getInt("id_khu_vuc");
            }
            return ID;
        }
        catch(Exception e){
            e.printStackTrace();
            return ID;
        }
    }
    public String getTenKhuVuc(int id_khu_vuc){
        String tenKhuVuc = null;
        String sql = "select ten_khu_vuc from Khu_vuc1 where id_khu_vuc = ?";
        try(Connection conn = KetNoiDB.getConnection()){
            PreparedStatement ppStm = conn.prepareStatement(sql);
            ppStm.setInt(1, id_khu_vuc);
            ResultSet rs = ppStm.executeQuery();
            if (rs.next()){
                tenKhuVuc = rs.getString("ten_khu_vuc");
            }
            return tenKhuVuc;
        }
        catch(Exception e){
            e.printStackTrace();
            return tenKhuVuc;

        }
    }
}
