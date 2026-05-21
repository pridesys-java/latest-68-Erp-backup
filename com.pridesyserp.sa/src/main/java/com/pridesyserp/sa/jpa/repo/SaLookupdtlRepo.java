package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaLookupdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SaLookupdtlRepo extends JpaRepository<SaLookupdtl, Long>{
    @Modifying
    @Query(value = "DELETE FROM SA_LOOKUPDTL WHERE LOOKUP_NO=:LOOKUP_NO", nativeQuery = true)
    public void delete(@Param("LOOKUP_NO") Long lookupNo);
}