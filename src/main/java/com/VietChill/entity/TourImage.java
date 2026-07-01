package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tour_images")
public class TourImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sr_no")
    private Integer srNo;

    @Column(name = "tour_id")
    private Integer tourId;

    private String image;
    private Integer thumb; // 1 là ảnh bìa, 0 là ảnh thường

    // --- GETTER VÀ SETTER ---
    public Integer getSrNo() { return srNo; }
    public void setSrNo(Integer srNo) { this.srNo = srNo; }
    public Integer getTourId() { return tourId; }
    public void setTourId(Integer tourId) { this.tourId = tourId; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Integer getThumb() { return thumb; }
    public void setThumb(Integer thumb) { this.thumb = thumb; }
}