package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEarnLeaveException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEarnLeaveExceptionRepo extends JpaRepository<HrEarnLeaveException, Long> {
}