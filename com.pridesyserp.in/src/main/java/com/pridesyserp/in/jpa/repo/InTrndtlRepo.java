package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InTrndtlRepo extends JpaRepository<InTrndtl, Long> {

	@Modifying
	@Query(value = "DELETE FROM IN_TRNDTL  WHERE TRND_NO=:TRND_NO", nativeQuery = true)
	public void delete(@Param("TRND_NO") Long trndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_TRN  WHERE TRN_NO=:TRN_NO", nativeQuery = true)
	public void deleteMaster(@Param("TRN_NO") Long trnNo);

	@Modifying
	@Query(value = "DELETE FROM IN_TRNDTL  WHERE TRN_NO=:TRN_NO", nativeQuery = true)
	public void deleteByTrnNo(@Param("TRN_NO") Long trnNo);

	@Modifying
	@Query(value = "UPDATE IN_TRNDTL\n" + "SET SS_MODIFIER = :SS_MODIFIER,\n" + "SS_MODIFIED_ON = :SS_MODIFIED_ON,\n"
			+ "UOM_NO = :UOM_NO,\n" + "ITEM_NO = :ITEM_NO,\n" + "EXP_DATE = :EXP_DATE,\n" + "RCV_QTY = :ISU_QTY,\n"
			+ "UNIT_PRICE = :UNIT_PRICE,\n" + "SS_OG_NO = :SS_OG_NO,\n" + "SOURCE_NO = :SOURCE_NO\n"
			+ "WHERE TRND_NO = :TRNDTL_NO\n" + "AND ITEM_NO = :ITEM_NO", nativeQuery = true)
	public void updateTrnDtl(@Param("ITEM_NO") Long itemNo, @Param("TRNDTL_NO") Long trnDtlNo,
			@Param("SOURCE_NO") Long sourceNo, @Param("SS_OG_NO") Long ssOgNo, @Param("SS_MODIFIER") Long ssModifier,
			@Param("SS_MODIFIED_ON") String ssModifierOn, @Param("UNIT_PRICE") Double unitePrice,
			@Param("ISU_QTY") Double isuQty, @Param("EXP_DATE") Date expDate, @Param("UOM_NO") Long uomNo);

	@Modifying
	@Query(value = "DELETE FROM IN_TRNDTL	\n"
			+ "WHERE TRND_NO  = :TRNDTL_NO AND ITEM_NO = :ITEM_NO", nativeQuery = true)
	public void deleteByTrnDtlNo(@Param("TRNDTL_NO") Long trnDtlNo, @Param("ITEM_NO") Long itemno);

	@Query(value = " SELECT TRND_NO FROM ( SELECT TRND_NO FROM IN_TRNDTL WHERE REF_TRND_NO = :REF_TRND_NO ) WHERE ROWNUM = 1 ", nativeQuery = true)
	public Long getTrndNoByRefTrndNo(@Param("REF_TRND_NO") Long refTrndNo);

	@Modifying
	@Query(value = "DELETE FROM IN_TRNDTL WHERE TRN_NO  = :TRN_NO", nativeQuery = true)
	public void deleteIntrndtlByTrnNo(@Param("TRN_NO") Long trnNo);
	
	@Query(value = "SELECT * FROM IN_TRNDTL WHERE REF_TRND_NO = :TRND_NO", nativeQuery = true)
	InTrndtl getInTrnDtlByRefTrnDtlNo(@Param("TRND_NO") Long trndNo);
	
	@Query(value = "SELECT * FROM IN_TRNDTL WHERE REF_TRND_NO = :TRND_NO", nativeQuery = true)
	List<InTrndtl> getInTrnDtlListByRefTrnDtlNo(@Param("TRND_NO") Long trndNo);
}