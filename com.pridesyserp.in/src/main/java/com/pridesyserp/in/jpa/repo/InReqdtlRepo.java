package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InReqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InReqdtlRepo extends JpaRepository<InReqdtl, Long>{ @Modifying
    @Query(value = "DELETE FROM IN_REQDTL  WHERE REQ_NO=:REQ_NO", nativeQuery = true)
    public void delete(@Param("REQ_NO") Long reqNo);
    
   
}
