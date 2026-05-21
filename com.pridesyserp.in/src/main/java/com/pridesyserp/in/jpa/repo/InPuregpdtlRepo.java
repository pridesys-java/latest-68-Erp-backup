package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPuregpdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InPuregpdtlRepo extends JpaRepository<InPuregpdtl, Long>{ 
    
    @Modifying
    @Query(value = "DELETE FROM IN_PUREGPDTL  WHERE PEGP_NO=:PEGP_NO", nativeQuery = true)
    public void delete(@Param("PEGP_NO") Long peGpNo);
}