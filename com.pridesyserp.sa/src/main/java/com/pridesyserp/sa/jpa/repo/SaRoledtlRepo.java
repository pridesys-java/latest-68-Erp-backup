package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaRoledtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SaRoledtlRepo extends JpaRepository<SaRoledtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM SA_ROLEDTL  WHERE ROLE_NO=:ROLE_NO", nativeQuery = true)
    public void delete(@Param("ROLE_NO") Long roleNo);
}
