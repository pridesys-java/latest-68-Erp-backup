package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrOtemp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrOtempRepo extends JpaRepository<HrOtemp, Long> {

    @Modifying
    @Query(value = "DELETE from HR_OTEMP\n"
            + "where REQDTL_NO in ( SELECT a.REQDTL_NO\n"
            + "  FROM HR_OTEMP A, HR_OTREQDTL B\n"
            + " WHERE A.REQDTL_NO = B.REQDTL_NO\n"
            + "  and b.REQ_NO in (SELECT REQ_NO FROM HR_OTREQ WHERE REQ_NO=:REQ_NO))", nativeQuery = true)
    public void delete(@Param("REQ_NO") Long reqNo);

    @Modifying
    @Query(value = "DELETE  FROM HR_OTEMP\n"
            + "WHERE REQDTL_NO  IN ( SELECT REQDTL_NO\n"
            + " FROM HR_OTREQDTL WHERE REQDTL_NO = :REQDTL_NO)", nativeQuery = true)
    public void deleteDtl(@Param("REQDTL_NO") Long reqDtlNo);

}
