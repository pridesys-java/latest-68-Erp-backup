package com.pridesyserp.bi.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.bi.jpa.entity.BiReportTemplate;

@Repository
public interface BiUserGrantobjRepo extends JpaRepository<BiReportTemplate, Long> {

}