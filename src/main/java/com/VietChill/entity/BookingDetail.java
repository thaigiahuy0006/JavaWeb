package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_details")
public class BookingDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer srNo; // Khóa chính

    private Integer bookingId; // Nối với bảng booking_order
    private String tourName; // Tên tour
    private Integer price; // Giá 1 người
    private Integer numPeople; // Số lượng người
    private Integer totalPay; // Tổng tiền
    private String userName; // Tên khách hàng
    private String phonenum; // Số điện thoại
    private String address; // Địa chỉ

    // --- Bác ấn Alt + Insert để tạo Getter và Setter ---
    public Integer getSrNo() { return srNo; }
    public void setSrNo(Integer srNo) { this.srNo = srNo; }
    public Integer getBookingId() { return bookingId; }
    public void setBookingId(Integer bookingId) { this.bookingId = bookingId; }
    public String getTourName() { return tourName; }
    public void setTourName(String tourName) { this.tourName = tourName; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
    public Integer getNumPeople() { return numPeople; }
    public void setNumPeople(Integer numPeople) { this.numPeople = numPeople; }
    public Integer getTotalPay() { return totalPay; }
    public void setTotalPay(Integer totalPay) { this.totalPay = totalPay; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getPhonenum() { return phonenum; }
    public void setPhonenum(String phonenum) { this.phonenum = phonenum; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}