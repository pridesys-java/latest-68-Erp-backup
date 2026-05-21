package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InTrntype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InTrntypeRepo extends JpaRepository<InTrntype, Long>{
@Modifying
    @Query(value = "DELETE FROM IN_TRNTYPE  WHERE TRNTYPE_NO=:TRNTYPE_NO", nativeQuery = true)
    public void delete(@Param("TRNTYPE_NO") Long trnTypeNo);
}

