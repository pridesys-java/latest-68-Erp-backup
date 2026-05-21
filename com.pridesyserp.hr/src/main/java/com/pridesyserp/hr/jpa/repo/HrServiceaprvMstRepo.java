package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrServiceaprvMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrServiceaprvMstRepo extends JpaRepository<HrServiceaprvMst, Long>{}