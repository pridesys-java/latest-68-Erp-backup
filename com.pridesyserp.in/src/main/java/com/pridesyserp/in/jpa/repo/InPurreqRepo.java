package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurreq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurreqRepo extends JpaRepository<InPurreq, Long> {
	@Modifying
	@Query(value = "     UPDATE IN_PURREQ\n" + "     SET WO_REQUIRED = 1\n"
			+ "     WHERE PREQ_NO =:PREQ_NO", nativeQuery = true)
	public void updateWorkOrder(@Param("PREQ_NO") Long pReqNo);

	@Modifying
	@Query(value = "     UPDATE IN_PURREQ\n" + "     SET LC_REQUIRED  = 1\n"
			+ "     WHERE PREQ_NO =:PREQ_NO", nativeQuery = true)
	public void updateLc(@Param("PREQ_NO") Long pReqNo);

	@Modifying
	@Query(value = "  UPDATE IN_PURREQ\n" + "SET PREQ_STAT=:PREQ_STAT\n"
			+ "WHERE   WHERE PREQ_NO=:PREQ_NO", nativeQuery = true)
	public void updateReqStat(@Param("PREQ_NO") Long pReqNo, @Param("PREQ_STAT") String pReqStat);

	@Query(value = " SELECT AUTO_GENERATE_PREQ_ID FROM IN_CONFIG ", nativeQuery = true)
	public Long autoGeneratePreqId();
	
	@Query(value = " SELECT NVL (ITEM_TYPE_WISE_APPROVAL, 0) FROM BMS.IN_CONFIG ", nativeQuery = true)
	public Long itemWiseApproval();

	@Query(value = " SELECT 1 FROM IN_PURREQDTL WHERE PREQ_NO = :PREQ_NO ", nativeQuery = true)
	public Long getItem(@Param("PREQ_NO") Long pReqNo);

	@Query(value = " SELECT COMPANY_ALIAS FROM SA_COMPANY WHERE COMPANY_NO = :G_COMPANY_NO ", nativeQuery = true)
	public String getCompanyAlias(@Param("G_COMPANY_NO") Long gCompanyNO);

	@Query(value = " SELECT ACTIVE_FLAG FROM SA_CONFIGID WHERE LOOKUPDTL_NO = 1022000008 ", nativeQuery = true)
	public String getActiveFlag();
	
	@Query(value = " SELECT F_SEQUENCE('S_IN_PURREQ') FROM DUAL ", nativeQuery = true)
	public Long getPkNo();
}
