package com.VietChill.repository;

import com.VietChill.entity.UserQuery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserQueryRepository extends JpaRepository<UserQuery, Integer> {
}