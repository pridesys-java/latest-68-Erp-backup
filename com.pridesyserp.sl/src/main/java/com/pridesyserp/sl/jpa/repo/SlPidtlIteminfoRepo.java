package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlPidtlIteminfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlPidtlIteminfoRepo extends JpaRepository<SlPidtlIteminfo, Long>{ @Modifying
    @Query(value = "DELETE FROM SL_PIDTL_ITEMINFO  WHERE PI_NO=:PI_NO", nativeQuery = true)
    public void delete(@Param("PI_NO") Long importNo);
}


