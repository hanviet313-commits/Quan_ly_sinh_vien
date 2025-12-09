/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Notification;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {
    private final Connection conn;

    public NotificationDAO() {
        conn = DBConnection.getConnection();
    }

    public List<Notification> getAllNotifications() {
    List<Notification> notifications = new ArrayList<>();
    String sql = "SELECT * FROM notifications ORDER BY created_at DESC";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            notifications.add(new Notification(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getString("target_group"),
                rs.getTimestamp("created_at"),
                rs.getInt("created_by")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return notifications;
}


    public void addNotification(Notification notification) {
        String sql = "INSERT INTO notifications (title, content, target_group, created_by) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, notification.getTitle());
            stmt.setString(2, notification.getContent());
            stmt.setString(3, notification.getTargetGroup());
            stmt.setInt(4, notification.getCreatedBy());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Notification> getNotificationsByTargetGroup(String targetGroup) {
    List<Notification> notifications = new ArrayList<>();
    String sql = "SELECT * FROM notifications WHERE target_group = ? OR target_group = 'ALL' ORDER BY created_at DESC";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, targetGroup); // Gán giá trị cho targetGroup
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            notifications.add(new Notification(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getString("target_group"),
                rs.getTimestamp("created_at"),
                rs.getInt("created_by")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return notifications;
}


public Notification getNotificationById(int id) {
    String sql = "SELECT * FROM notifications WHERE id = ?";
    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return new Notification(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getString("target_group"),
                rs.getTimestamp("created_at"),
                rs.getInt("created_by")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
public void updateNotification(Notification notification) {
    String sql = "UPDATE notifications SET title = ?, content = ?, target_group = ? WHERE id = ?";
    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, notification.getTitle());
        stmt.setString(2, notification.getContent());
        stmt.setString(3, notification.getTargetGroup());
        stmt.setInt(4, notification.getId());
        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void deleteNotification(int id) {
    String sql = "DELETE FROM notifications WHERE id = ?";
    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, id);
        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
