package com.VietChill.repository;

import com.VietChill.entity.BookingOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingOrderRepository extends JpaRepository<BookingOrder, Integer> {
    // Lấy toàn bộ đơn hàng của 1 user, xếp cái mới nhất lên đầu
    java.util.List<BookingOrder> findByUserIdOrderByBookingIdDesc(Integer userId);
}