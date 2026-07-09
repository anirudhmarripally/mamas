package com.MAMA.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Repository;

import com.MAMA.Models.IncidentReport;

@Repository
public interface IncidentReportRepo extends JpaRepository<IncidentReport, Long>{

}
