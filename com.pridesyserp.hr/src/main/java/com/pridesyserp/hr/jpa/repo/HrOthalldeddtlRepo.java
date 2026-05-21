package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrOthalldeddtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrOthalldeddtlRepo extends JpaRepository<HrOthalldeddtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_OTHALLDEDDTL  WHERE OTHALLDED_NO=:OTHALLDED_NO", nativeQuery = true)
    public void delete(@Param("OTHALLDED_NO") Long othAllDedNo);

}
