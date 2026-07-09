package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.OrderListEntity;

public interface OrderListRepo extends JpaRepository<OrderListEntity, Long>{

}
