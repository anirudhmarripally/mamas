package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.RazorPayEntity;

public interface RazorPayRepo extends JpaRepository<RazorPayEntity, Long> {
}
