package com.VietChill.repository;

import com.VietChill.entity.BookingDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingDetailRepository extends JpaRepository<BookingDetail, Integer> {
    // Dạy Java cách tìm chi tiết hóa đơn dựa vào ID của đơn hàng
    BookingDetail findByBookingId(Integer bookingId);
}