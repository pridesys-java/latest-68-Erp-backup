package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAitPolDtl;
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
public interface HrAitPolDtlRepo extends JpaRepository<HrAitPolDtl, Long> {

    @Modifying
    @Query(value = "SELECT * FROM HR_AIT_POL_DTL WHERE AIT_POL_NO=:AIT_POL_NO", nativeQuery = true)
    public List<HrAitPolDtl> findAllByPolNo(@Param("AIT_POL_NO") Long AIT_POL_NO);

}
