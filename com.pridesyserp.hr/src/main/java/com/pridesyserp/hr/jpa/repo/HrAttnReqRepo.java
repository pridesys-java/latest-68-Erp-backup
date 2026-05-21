package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrAttnReqRepo extends JpaRepository<HrAttnReq, Long>{@Modifying
     @Query(value = "DELETE FROM HR_ATTN_REQ  WHERE ATTN_REQMST_NO=:ATTN_REQMST_NO",nativeQuery = true)
     public void delete(@Param("ATTN_REQMST_NO") Long attnReqMst);


}