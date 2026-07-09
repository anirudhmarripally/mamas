package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Long>{

}
