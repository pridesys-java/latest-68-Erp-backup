package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrJobtitleGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrJobtitleGradeRepo extends JpaRepository<HrJobtitleGrade, Long>{
    
}