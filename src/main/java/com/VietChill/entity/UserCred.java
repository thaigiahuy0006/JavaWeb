package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_cred")
public class UserCred {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String email;
    private String address;
    private String phonenum;
    private String pincode;
    private String dob;
    private String profile = "default.png";

    @Column(name = "password")
    private String pass;

    // --- BỔ SUNG 3 BIẾN HTML ĐANG ĐÒI HỎI ---
    @Column(name = "is_verified")
    private Integer isVerified = 0;

    private Integer status = 1;
    private String datentime;

    // --- TOÀN BỘ GETTER VÀ SETTER ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhonenum() { return phonenum; }
    public void setPhonenum(String phonenum) { this.phonenum = phonenum; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getProfile() { return profile; }
    public void setProfile(String profile) { this.profile = profile; }
    public String getPass() { return pass; }
    public void setPass(String pass) { this.pass = pass; }
    public Integer getIsVerified() { return isVerified; }
    public void setIsVerified(Integer isVerified) { this.isVerified = isVerified; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getDatentime() { return datentime; }
    public void setDatentime(String datentime) { this.datentime = datentime; }
}