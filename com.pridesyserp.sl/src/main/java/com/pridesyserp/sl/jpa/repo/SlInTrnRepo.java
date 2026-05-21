package com.pridesyserp.sl.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pridesyserp.sl.jpa.entity.SlInTrn;

public interface SlInTrnRepo extends JpaRepository<SlInTrn, Long> {
}