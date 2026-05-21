package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPensionApproval;
import com.pridesyserp.hr.jpa.entity.HrPensionNominee;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Repository
public interface HrPensionApprovalRepo extends JpaRepository<HrPensionApproval, Long> {

    @Modifying
    @Query(value = "SELECT * FROM HR_PENSION_APPROVAL WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public List<HrPensionApproval> findAllPensionApproval(@Param("PENSION_NO") Long PENSION_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_PENSION_APPROVAL WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public List<HrPensionApproval> deleteByPensionNo(@Param("PENSION_NO") Long PENSION_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_PENSION_APPROVAL WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public void deleteAllPensionApprovalByPensionNo(@Param("PENSION_NO") Long PENSION_NO);

}
