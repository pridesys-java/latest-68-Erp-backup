package com.pridesyserp.ac.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pridesyserp.ac.jpa.entity.FaInTrndtl;

import java.sql.Date;

@Repository
public interface FaInTrndtlRepoOld extends JpaRepository<FaInTrndtl, Long>{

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
    @Query(value = "UPDATE IN_TRNDTL\n"
            + "SET SS_MODIFIER = :SS_MODIFIER,\n"
            + "SS_MODIFIED_ON = :SS_MODIFIED_ON,\n"
            + "UOM_NO = :UOM_NO,\n"
            + "ITEM_NO = :ITEM_NO,\n"
            + "EXP_DATE = :EXP_DATE,\n"
            + "RCV_QTY = :ISU_QTY,\n"
            + "UNIT_PRICE = :UNIT_PRICE,\n"
            + "SS_OG_NO = :SS_OG_NO,\n"
            + "SOURCE_NO = :SOURCE_NO\n"
            + "WHERE TRND_NO = :TRNDTL_NO\n"
            + "AND ITEM_NO = :ITEM_NO", nativeQuery = true)
    public void updateTrnDtl(@Param("ITEM_NO") Long itemNo, @Param("TRNDTL_NO") Long trnDtlNo, @Param("SOURCE_NO") Long sourceNo, @Param("SS_OG_NO") Long ssOgNo,
                             @Param("SS_MODIFIER") Long ssModifier, @Param("SS_MODIFIED_ON") String ssModifierOn, @Param("UNIT_PRICE") Double unitePrice, @Param("ISU_QTY") Double isuQty, @Param("EXP_DATE") Date expDate, @Param("UOM_NO") Long uomNo);

    @Modifying
    @Query(value = "DELETE FROM IN_TRNDTL	\n"
            + "WHERE TRND_NO  = :TRNDTL_NO AND ITEM_NO = :ITEM_NO", nativeQuery = true)
    public void deleteByTrnDtlNo(@Param("TRNDTL_NO") Long trnDtlNo,@Param("ITEM_NO") Long itemno);
}