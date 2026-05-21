package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWoterm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InWotermRepo extends JpaRepository<InWoterm, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_WOTERM  WHERE WO_NO=:WO_NO", nativeQuery = true)
    public void deleteByWo(@Param("WO_NO") Long woNo);
}
