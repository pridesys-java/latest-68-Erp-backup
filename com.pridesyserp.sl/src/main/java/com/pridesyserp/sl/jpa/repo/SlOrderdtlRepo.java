package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlOrderdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlOrderdtlRepo extends JpaRepository<SlOrderdtl, Long> {

   @Modifying
    @Query(value = "DELETE FROM SL_ORDERDTL  WHERE SO_NO=:SO_NO", nativeQuery = true)
    public void delete(@Param("SO_NO") Long soNo);
}