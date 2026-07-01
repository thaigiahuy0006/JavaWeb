package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tours")
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String location; // Đã thêm biến location
    private String duration; // Đã thêm biến duration
    private Integer price;
    private String description;
    private Integer status = 1;
    private Integer removed = 0;

    // ==========================================
    // GETTER VÀ SETTER
    // ==========================================

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Integer getRemoved() { return removed; }
    public void setRemoved(Integer removed) { this.removed = removed; }

    @Transient // Chú thích này giúp Spring Boot biết đây là trường tạm thời, không tìm trong bảng tours
    private String thumbnail;

    // Thêm Getter và Setter cho thumbnail
    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

}