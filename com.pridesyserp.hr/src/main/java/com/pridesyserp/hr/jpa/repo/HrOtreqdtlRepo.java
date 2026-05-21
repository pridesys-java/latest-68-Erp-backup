package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrOtreqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrOtreqdtlRepo extends JpaRepository<HrOtreqdtl, Long>{

@Modifying
    @Query(value = "DELETE FROM HR_OTREQDTL  WHERE REQ_NO=:REQ_NO", nativeQuery = true)
    public void delete(@Param("REQ_NO") Long reqNo);
}