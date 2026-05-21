package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEarnLeaveExceptionMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEarnLeaveExceptionMstRepo extends JpaRepository<HrEarnLeaveExceptionMst, Long> {
}