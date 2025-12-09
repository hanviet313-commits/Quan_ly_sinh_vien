/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author tranh
 */


import java.sql.Timestamp;

public class Notification {
    private int id;
    private String title;
    private String content;
    private String targetGroup; // ALL, STUDENT, TEACHER, ADMIN
    private Timestamp createdAt;
    private int createdBy;

    // Constructor
    public Notification(int id, String title, String content, String targetGroup, Timestamp createdAt, int createdBy) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.targetGroup = targetGroup;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
    }

    public Notification(String title, String content, String targetGroup, int createdBy) {
        this.title = title;
        this.content = content;
        this.targetGroup = targetGroup;
        this.createdBy = createdBy;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTargetGroup() {
        return targetGroup;
    }

    public void setTargetGroup(String targetGroup) {
        this.targetGroup = targetGroup;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return "Notification [id=" + id + ", title=" + title + ", content=" + content +
                ", targetGroup=" + targetGroup + ", createdAt=" + createdAt + ", createdBy=" + createdBy + "]";
    }
}

