package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrManpowerAllocationMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrManpowerAllocationMstRepo extends JpaRepository<HrManpowerAllocationMst, Long>{}