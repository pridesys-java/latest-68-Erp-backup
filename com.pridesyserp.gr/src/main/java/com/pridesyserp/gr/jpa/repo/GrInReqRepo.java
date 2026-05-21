package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InReq;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GrInReqRepo extends JpaRepository<InReq, Long> {
	@Query(value = " SELECT 'FIR'||TO_CHAR(:TODAY,'YYMM')||F_SEQUENCE_COM ('S_IN_REQ', :COMPANY_NO) FROM DUAL ", nativeQuery = true)
	public String getReqId(@Param("TODAY") LocalDate today, @Param("COMPANY_NO") Long companyNo);
}