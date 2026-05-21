package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBillAllowDedDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Repository
public interface HrBillAllowDedDtlRepo extends JpaRepository<HrBillAllowDedDtl, Long> {

//    @Modifying
//    @Query(value = "SELECT * FROM HR_BILL_ALLOW_DED_DTL WHERE BILL_ALLOW_DED_MST_NO=:BILL_ALLOW_DED_MST_NO", nativeQuery = true)
//    public List<HrBillAllowDedDtl> findAllBillDetailsByMstNo(@Param("BILL_ALLOW_DED_MST_NO") Long BILL_ALLOW_DED_MST_NO);
//
//    @Modifying
//    @Query(value = "DELETE FROM HR_BILL_ALLOW_DED_DTL WHERE BILL_ALLOW_DED_MST_NO=:BILL_ALLOW_DED_MST_NO", nativeQuery = true)
//    public void deleteByBillAllowMstNo(@Param("BILL_ALLOW_DED_MST_NO") Long BILL_ALLOW_DED_MST_NO);

}
