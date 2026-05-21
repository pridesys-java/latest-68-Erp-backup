package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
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
public interface HrElementPolDtlRepo extends JpaRepository<HrElementPolDtl, Long> {

    @Modifying
    @Query(value = "SELECT * FROM HR_ELEMENT_POL_DTL WHERE ELEMENT_POL_MST_NO=:ELEMENT_POL_MST_NO", nativeQuery = true)
    public List<HrElementPolDtl> findAllPolicies(@Param("ELEMENT_POL_MST_NO") Long ELEMENT_POL_MST_NO);

    @Modifying
    @Query(value = "DELETE FROM HR_ELEMENT_POL_DTL WHERE ELEMENT_POL_DTL_NO=:ELEMENT_POL_DTL_NO", nativeQuery = true)
    public void delete(@Param("ELEMENT_POL_DTL_NO") Long ELEMENT_POL_DTL_NO);

}
