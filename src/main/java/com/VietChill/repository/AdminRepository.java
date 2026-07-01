package com.VietChill.repository;

import com.VietChill.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    // Tìm Admin bằng Cả Tên đăng nhập và Mật khẩu
    Admin findByAdminNameAndAdminPass(String adminName, String adminPass);
}