package com.VietChill.repository;

import com.VietChill.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Integer> {

    // Hàm 1: Lấy đúng 3 tour mới nhất (Dùng cho Trang Chủ)
    List<Tour> findTop3ByStatusAndRemovedOrderByIdDesc(Integer status, Integer removed);

    // Hàm 2: Lấy TOÀN BỘ tour (Dùng cho trang Danh sách Tours)
    List<Tour> findByStatusAndRemovedOrderByIdDesc(Integer status, Integer removed);
    // Dành cho Admin: Lấy TẤT CẢ các Tour chưa bị xóa (Bao gồm cả ẩn và hiện)
    List<Tour> findByRemovedOrderByIdDesc(Integer removed);
    @Query("SELECT t FROM Tour t WHERE t.status = 1 AND t.removed = 0 AND (t.name LIKE %:keyword% OR t.location LIKE %:keyword%) ORDER BY t.id DESC")
    List<Tour> searchActiveTours(@Param("keyword") String keyword);
}
