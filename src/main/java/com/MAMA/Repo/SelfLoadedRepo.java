package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MAMA.Models.SelfLoadedEntity;

public interface SelfLoadedRepo extends JpaRepository<SelfLoadedEntity, Long> {

}
