package com.VietChill.repository;

import com.VietChill.entity.UserCred;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCredRepository extends JpaRepository<UserCred, Integer> {

    // tìm user bằng Email hoặc Số điện thoại
    UserCred findByEmailOrPhonenum(String email, String phonenum);

    //báo lỗi nếu khách nhập email đã tồn tại khi đăng ký
    boolean existsByEmail(String email);
}