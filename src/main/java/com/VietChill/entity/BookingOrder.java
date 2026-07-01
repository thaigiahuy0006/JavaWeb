package com.VietChill.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_order")
public class BookingOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId; // Khóa chính

    private Integer userId; // ID của khách hàng
    private Integer tourId; // ID của Tour được đặt
    private String startDate; // Ngày khởi hành
    private String orderId; // Mã đơn hàng (VD: ORD_12345)
    private String bookingStatus; // Trạng thái (pending, booked, cancelled)
    private String transId; // Mã giao dịch thanh toán
    private Integer transAmt; // Số tiền thanh toán
    private String transStatus; // Trạng thái giao dịch

    @Column(name = "refund")
    private Integer refund = 0;

    // --- Bác ấn Alt + Insert để tạo Getter và Setter cho tất cả biến nhé ---
    public Integer getBookingId() { return bookingId; }
    public void setBookingId(Integer bookingId) { this.bookingId = bookingId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getTourId() { return tourId; }
    public void setTourId(Integer tourId) { this.tourId = tourId; }
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
    public String getTransId() { return transId; }
    public void setTransId(String transId) { this.transId = transId; }
    public Integer getTransAmt() { return transAmt; }
    public void setTransAmt(Integer transAmt) { this.transAmt = transAmt; }
    public String getTransStatus() { return transStatus; }
    public void setTransStatus(String transStatus) { this.transStatus = transStatus; }
    public Integer getRefund() {
        return refund;
    }

    public void setRefund(Integer refund) {
        this.refund = refund;
    }
}