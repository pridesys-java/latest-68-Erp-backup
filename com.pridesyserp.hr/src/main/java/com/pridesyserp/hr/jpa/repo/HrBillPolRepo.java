package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBillPol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrBillPolRepo extends JpaRepository<HrBillPol, Long>{

 @Modifying
    @Query(value = "DELETE FROM HR_BILL_POL  WHERE ELEMENT_POL_DTL_NO=:ELEMENT_POL_DTL_NO", nativeQuery = true)
    public void delete(@Param("ELEMENT_POL_DTL_NO") Long elementPolDtlNo);
    
    
    @Modifying
    @Query(value = "DELETE  FROM HR_BILL_POL\n" +
"           WHERE ELEMENT_POL_DTL_NO IN ( SELECT A.ELEMENT_POL_DTL_NO\n" +
"             FROM HR_BILL_POL A, HR_ELEMENT_POL_DTL B\n" +
"            WHERE A.ELEMENT_POL_DTL_NO = B.ELEMENT_POL_DTL_NO\n" +
"            AND B.ELEMENT_POL_MST_NO IN (SELECT ELEMENT_POL_MST_NO FROM HR_ELEMENT_POL_MST WHERE ELEMENT_POL_MST_NO=:ELEMENT_POL_MST_NO))\n" +
"            ", nativeQuery = true)
    public void deleteByMasterPk(@Param("ELEMENT_POL_MST_NO") Long elementPostNo);

}