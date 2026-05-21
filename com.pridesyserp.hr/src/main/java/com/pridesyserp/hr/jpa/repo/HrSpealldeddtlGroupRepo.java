package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSpealldeddtlGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSpealldeddtlGroupRepo extends JpaRepository<HrSpealldeddtlGroup, Long>{@Modifying
    @Query(value = "DELETE FROM HR_SPEALLDEDDTL_GROUP  WHERE SPALLDED_GROUP_NO=:SPALLDED_GROUP_NO", nativeQuery = true)
    public void delete(@Param("SPALLDED_GROUP_NO") Long spalldedGroupNo);
}
