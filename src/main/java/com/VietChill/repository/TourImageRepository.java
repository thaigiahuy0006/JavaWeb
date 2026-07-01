package com.VietChill.repository;

import com.VietChill.entity.TourImage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TourImageRepository extends JpaRepository<TourImage, Integer> {
    // Tìm ảnh bìa của một Tour (dựa vào tour_id và thumb = 1)
    TourImage findByTourIdAndThumb(Integer tourId, Integer thumb);

    // Tìm toàn bộ ảnh của một Tour (dùng cho trang Chi tiết Tour sau này)
    List<TourImage> findByTourId(Integer tourId);
}