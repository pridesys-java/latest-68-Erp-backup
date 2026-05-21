package com.pridesyserp.bi.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.bi.jpa.entity.BiUserGrantobj;

@Repository
public interface BiReportTemplateRepo extends JpaRepository<BiUserGrantobj, Long> {

}