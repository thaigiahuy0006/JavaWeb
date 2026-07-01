package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_queries")
public class UserQuery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer srNo;

    private String name;
    private String email;
    private String subject;
    private String message;
    private String datentime;
    private Integer seen = 0; // Mặc định 0 là Admin chưa đọc

    // --- Bác ấn Alt + Insert tạo Getter/Setter nhé ---
    public Integer getSrNo() { return srNo; }
    public void setSrNo(Integer srNo) { this.srNo = srNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getDatentime() { return datentime; }
    public void setDatentime(String datentime) { this.datentime = datentime; }
    public Integer getSeen() { return seen; }
    public void setSeen(Integer seen) { this.seen = seen; }
}