package com.pridesyserp.hr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.pridesyserp.hr.jpa.entity.HrIncrementReq;

@Repository
public interface HrIncrementReqRepo extends JpaRepository<HrIncrementReq, Long> {
	@Query(value = "SELECT REQ_STATUS FROM HR_INCREMENT_REQ WHERE INCREMENT_REQ_NO=:INCREMENT_REQ_NO", nativeQuery = true)
	String getApproveStatus(@Param("INCREMENT_REQ_NO") Long irNo);
}
