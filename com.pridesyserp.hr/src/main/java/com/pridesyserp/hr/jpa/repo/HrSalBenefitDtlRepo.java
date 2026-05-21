
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalBenefitDtl;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 10, 2022
 */
@Repository
public interface HrSalBenefitDtlRepo extends JpaRepository<HrSalBenefitDtl, Long>{
    
    @Modifying
//    @Query(value = "DELETE FROM HR_SAL_BENEFIT_DTL WHERE SAL_BENEFIT_MST_NO =:SAL_BENEFIT_MST_NO", nativeQuery = true)
    @Query(value = "DELETE FROM HR_SAL_BENEFIT_DTL WHERE SAL_BENEFIT_DTL_NO IN (SELECT SAL_BENEFIT_DTL_NO FROM HR_SAL_BENEFIT_DTL WHERE SAL_BENEFIT_MST_NO=:SAL_BENEFIT_MST_NO)", nativeQuery = true)
    public void deleteBySalBenefitMstNo(@Param("SAL_BENEFIT_MST_NO") Long SAL_BENEFIT_MST_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_SAL_BENEFIT_EMP  WHERE SAL_BENEFIT_DTL_NO=:SAL_BENEFIT_DTL_NO", nativeQuery = true)
    public void deleteSalBenefitEmp(@Param("SAL_BENEFIT_DTL_NO") Long SAL_BENEFIT_DTL_NO);
    

    @Modifying
    @Query(value = "SELECT * FROM HR_SAL_BENEFIT_DTL WHERE SAL_BENEFIT_MST_NO=:SAL_BENEFIT_MST_NO", nativeQuery = true)
    public List<HrSalBenefitDtl> findAllByMstNo(@Param("SAL_BENEFIT_MST_NO") Long SAL_BENEFIT_MST_NO);
    
}
