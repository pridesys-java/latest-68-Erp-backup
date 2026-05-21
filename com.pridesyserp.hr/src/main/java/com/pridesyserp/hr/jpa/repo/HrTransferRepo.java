package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrTransfer;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrTransferRepo extends JpaRepository<HrTransfer, Long> {
	@Modifying
	@Query(value = "UPDATE SA_COMPANY SET ID_CARD_SIGN_EMP  = :ID_CARD_SIGN_EMP ,"
			+ "SETTLEMENT_BY  = :SETTLEMENT_BY ,LEAVE_APP_TO_EMP = :LEAVE_APP_TO_EMP,  BANK_STATEMENT_SIGNATORY  = :BANK_STATEMENT_SIGNATORY"
			+ "SS_OG_NO  = :SS_OG_NO ,SS_CREATED_ON  = :SS_CREATED_ON"
			+ "SS_MODIFIER   = :SS_MODIFIER,SS_COMPANY_NO   = :SS_COMPANY_NO"
			+ " WHERE COMPANY_NO =:G_COMPANY_NO", nativeQuery = true)
	public void update(@Param("G_COMPANY_NO") Long companyNo, @Param("ID_CARD_SIGN_EMP") Long idCardSignEmp,
			@Param("SETTLEMENT_BY") Long settlementby, @Param("LEAVE_APP_TO_EMP") Long leaveAppToEmp,
			@Param("BANK_STATEMENT_SIGNATORY") Long bankSignatory, @Param("SS_OG_NO") Long ogNo,
			@Param("SS_CREATED_ON") String createdOn, @Param("SS_MODIFIER") Long ssModifier,
			@Param("SS_COMPANY_NO") Long ssCompanyNo);

	@Modifying
	@Query(value = "UPDATE  HR_EMP SET NEXT_INCR_DATE =:NEXT_INCR_DATE  WHERE EMP_NO=:EMP_NO", nativeQuery = true)
	public void updateHrEmp(@Param("EMP_NO") Long empNo, @Param("NEXT_INCR_DATE") Date nextIncrDate);

	@Modifying
	@Query(value = "UPDATE HR_TRANSFER T  SET T.NEXT_TRANSFER_DATE = NULL    WHERE T.TRANSFER_NO = :TRANSFER_NO", nativeQuery = true)
	public void updateHrTransfer(@Param("TRANSFER_NO") Long transferNo);

	@Modifying
	@Query(value = "DELETE HR_TRANSFER WHERE TRANSFER_NO= :TRANSFER_NO", nativeQuery = true)
	public void deleteHrTransfer(@Param("TRANSFER_NO") Long transferNo);

	@Modifying
	@Query(value = "DELETE FROM HR_EMPPAYROLLDTL  WHERE EMPPAYROLL_NO =:EMPPAYROLL_NO ", nativeQuery = true)
	public void deleteEmpParollDtl(@Param("EMPPAYROLL_NO") Long empPayroll);

	@Modifying
	@Query(value = "DELETE FROM HR_EMPPAYROLL  WHERE EMPPAYROLL_NO =:EMPPAYROLL_NO ", nativeQuery = true)
	public void deleteEmpParoll(@Param("EMPPAYROLL_NO") Long empPayroll);

	@Modifying
	@Query(value = "UPDATE HR_TRANSFER\n" + "   SET NEXT_TRANSFER_DATE   = :TRANSFER_DATE - 1\n"
			+ " WHERE TRANSFER_NO = :TRANSFER_NO", nativeQuery = true)
	public void updateAfterSave(@Param("TRANSFER_NO") Long trnNo, @Param("TRANSFER_DATE") Date trnDate);

	@Modifying
	@Query(value = "UPDATE HR_TRANSFER\n" + "   SET NEXT_TRANSFER_DATE   = NULL\n"
			+ " WHERE TRANSFER_NO = :TRANSFER_NO", nativeQuery = true)
	public void updateAfterDelete(@Param("TRANSFER_NO") Long trnNo);

	@Query(value = "SELECT BU_NO FROM HR_BU WHERE BU_NAME = :BU_NAME", nativeQuery = true)
	public Long getBuNoByBuName(@Param("BU_NAME") String buName);

	@Query(value = "SELECT LINE_NO FROM HR_LINE WHERE LINE_NAME = :LINE_NAME", nativeQuery = true)
	public Long getLineNoByLineName(@Param("LINE_NAME") String lineName);
	
	@Query(value = "SELECT JOBTITLE_NO FROM HR_JOBTITLE WHERE JOBTITLE = :JOBTITLE", nativeQuery = true)
	public Long getJobtitleNoByJobtitle(@Param("JOBTITLE") String jobtitle);
	
	@Query(value = "SELECT JOBTITLE FROM HR_JOBTITLE WHERE JOBTITLE_NO = :JOBTITLE_NO", nativeQuery = true)
	public String getJobtitleByJobtitleNo(@Param("JOBTITLE_NO") Long jobtitleNo);
	
	@Query(value = "SELECT SCALE_NO FROM HR_PAYSCALE WHERE JOBTITLE_NO = :JOBTITLE_NO", nativeQuery = true)
	public Long getScaleNoByJobtitleNO(@Param("JOBTITLE_NO") Long jobtitleNO);
	
	@Query(value = "SELECT LOOKUPDTL_NO FROM SA_LOOKUPDTL WHERE LOOKUP_NO =1015 AND DTL_NAME =:DTL_NAME", nativeQuery = true)
	public Long getLookupdtlNoByDtlName(@Param("DTL_NAME") String dtlName);
	
	@Query(value = "SELECT DTL_NAME FROM SA_LOOKUPDTL WHERE LOOKUPDTL_NO  = :LOOKUPDTL_NO", nativeQuery = true)
	public String getJobTypeByJobTypeNO(@Param("LOOKUPDTL_NO") Long dtlNo);
	
	@Query(value = "SELECT LINE_NAME FROM HR_LINE WHERE LINE_NO = :LINE_NO", nativeQuery = true)
	String getLineNameByLineNo(@Param("LINE_NO") Long lineNo);
	
	@Query(value = "SELECT BU_NAME FROM HR_BU WHERE BU_NO = :BU_NO", nativeQuery = true)
	String getBuNameByBuNo(@Param("BU_NO") Long buNo);

}
