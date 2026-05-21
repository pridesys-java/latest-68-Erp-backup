package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAttnException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrAttnExceptionRepo extends JpaRepository<HrAttnException, Long>{ @Modifying
     @Query(value = "DELETE FROM HR_ATTN_EXCEPTION  WHERE ATTN_EXCEPTION_MST_NO=:ATTN_EXCEPTION_MST_NO",nativeQuery = true)
     public void delete(@Param("ATTN_EXCEPTION_MST_NO") Long mstNo);


}