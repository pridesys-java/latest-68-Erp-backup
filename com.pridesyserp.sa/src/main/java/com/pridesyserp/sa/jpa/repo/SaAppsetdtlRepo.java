
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaAppsetdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SaAppsetdtlRepo extends JpaRepository<SaAppsetdtl, Long>{
    @Modifying
    @Query(value = "DELETE FROM SA_APPSETDTL  WHERE APPSET_NO=:APPSET_NO", nativeQuery = true)
    public void delete(@Param("APPSET_NO") Long appsetNo);
    
}
