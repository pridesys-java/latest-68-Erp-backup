package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAitPol;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface HrAitPolRepo extends JpaRepository<HrAitPol, Long> {

    @Modifying
    @Query(value = "SELECT * FROM HR_AIT_POL WHERE ELEMENT_POL_DTL_NO=:ELEMENT_POL_DTL_NO", nativeQuery = true)
    public List<HrAitPol> findAllByPolDtlNo(@Param("ELEMENT_POL_DTL_NO") Long ELEMENT_POL_DTL_NO);

}
