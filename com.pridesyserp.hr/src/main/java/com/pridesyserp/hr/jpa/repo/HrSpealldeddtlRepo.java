package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSpealldeddtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSpealldeddtlRepo extends JpaRepository<HrSpealldeddtl, Long>{@Modifying
     @Query(value = "DELETE FROM HR_SPEALLDEDDTL  WHERE SPALLDED_NO=:SPALLDED_NO",nativeQuery = true)
     public void delete(@Param("SPALLDED_NO") Long spalldedNo);


}