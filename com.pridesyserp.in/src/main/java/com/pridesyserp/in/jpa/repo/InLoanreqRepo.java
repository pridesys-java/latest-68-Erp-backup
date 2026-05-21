package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLoanreq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface InLoanreqRepo extends JpaRepository<InLoanreq, Long> {
	@Query(value = "SELECT 'LR'||?||TO_CHAR(SYSDATE,'YYMM')||LPAD(F_SEQUENCE('S_IN_LOANREQ_REQ_ID'),4,'0') FROM DUAL", 
		       nativeQuery = true)
		String getLoanReqId(String loanReqType);

}