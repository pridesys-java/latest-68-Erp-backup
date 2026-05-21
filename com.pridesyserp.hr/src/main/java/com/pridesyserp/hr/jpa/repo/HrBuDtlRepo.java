
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBuDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrBuDtlRepo extends JpaRepository <HrBuDtl,Long> {
    @Modifying
    @Query(value = "DELETE FROM HR_BUDTL  WHERE BU_NO=:BU_NO", nativeQuery = true)
    public void delete(@Param("BU_NO") Long buNo);
    
}
