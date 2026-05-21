package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InGengatereturndtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InGengatereturndtlRepo extends JpaRepository<InGengatereturndtl, Long>{ @Modifying
    @Query(value = "DELETE FROM IN_GENGATERETURNDTL  WHERE GENGATERETURN_NO=:GENGATERETURN_NO", nativeQuery = true)
    public void delete(@Param("GENGATERETURN_NO") Long genGateReturnno);
}