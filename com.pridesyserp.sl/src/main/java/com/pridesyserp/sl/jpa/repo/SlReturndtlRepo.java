package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlReturndtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlReturndtlRepo extends JpaRepository<SlReturndtl, Long>{
    @Modifying
     @Query(value = "DELETE FROM SL_RETURNDTL  WHERE SR_NO=:SR_NO",nativeQuery = true)
     public void deleteDetail(@Param("SR_NO") Long srNo);
     
     @Modifying
     @Query(value = "DDELETE SL_TRAN WHERE DOC_NO=:SR_NO\n" +
"    AND INV_NO = :SI_NO\n" +
"    AND DOC_TYPE='RT'",nativeQuery = true)
     public void deleteTran(@Param("SR_NO") Long srNo,@Param("SI_NO") Long slNo);
}