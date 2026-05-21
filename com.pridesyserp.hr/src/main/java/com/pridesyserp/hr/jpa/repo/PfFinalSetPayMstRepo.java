package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.PfFinalSetPayMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PfFinalSetPayMstRepo extends JpaRepository<PfFinalSetPayMst, Long>{}