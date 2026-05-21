package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrElementPolPayroll;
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
public interface HrPensionNomineeRepo extends JpaRepository<HrPensionNominee, Long> {

    @Modifying
    @Query(value = "SELECT * FROM HR_PENSION_NOMINEE WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public List<HrPensionNominee> findAllNominees(@Param("PENSION_NO") Long PENSION_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_PENSION_NOMINEE WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public List<HrPensionNominee> deleteByPensionNo(@Param("PENSION_NO") Long PENSION_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_PENSION_NOMINEE WHERE PENSION_NO=:PENSION_NO", nativeQuery = true)
    public void deleteAllNomineeByPensionNo(@Param("PENSION_NO") Long PENSION_NO);

}
