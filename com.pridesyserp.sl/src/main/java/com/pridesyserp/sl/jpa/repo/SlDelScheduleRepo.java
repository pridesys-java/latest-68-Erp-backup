package com.pridesyserp.sl.jpa.repo;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pridesyserp.sl.jpa.entity.SlDelSchedule;

@Repository
public interface SlDelScheduleRepo extends JpaRepository <SlDelSchedule, Long>{
	@Modifying
	@Transactional
	@Query(value = "UPDATE IN_TRN SET BILL_SEND_BY = :BILL_SEND_BY_NO WHERE TRN_NO = :TRN_NO", nativeQuery = true)
	int updateBillSendByFlag1(@Param("TRN_NO") Long TRN_NO, @Param("BILL_SEND_BY_NO") Long BILL_SEND_BY_NO);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE IN_TRN SET BILL_SEND_BY = NULL WHERE TRN_NO = :TRN_NO", nativeQuery = true)
	int updateBillSendByFlag0(@Param("TRN_NO") Long TRN_NO);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE IN_TRN SET BILL_RCV_TIME = SYSDATE, BILL_RCV_FLAG = 1 WHERE TRN_NO = :TRN_NO", nativeQuery = true)
	int updateBillRcvFlag1(@Param("TRN_NO") Long TRN_NO);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE IN_TRN SET BILL_RCV_TIME = Null, BILL_RCV_FLAG = 0 WHERE TRN_NO = :TRN_NO", nativeQuery = true)
	int updateBillRcvFlag0(@Param("TRN_NO") Long TRN_NO);
}
