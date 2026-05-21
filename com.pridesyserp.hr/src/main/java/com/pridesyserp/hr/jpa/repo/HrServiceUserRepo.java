package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrServiceUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrServiceUserRepo extends JpaRepository<HrServiceUser, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_SERVICE_USER\n" +
"WHERE SERVICE_USER_NO IN ( SELECT A.SERVICE_USER_NO\n" +
"  FROM HR_SERVICE_USER A, HR_SERVICEAPRV_DTL B\n" +
" WHERE A.SERVICEAPRVDTL_NO = B.SERVICEAPRVDTL_NO\n" +
"  AND B.SERVICEAPRV_NO IN (SELECT SERVICEAPRV_NO FROM HR_SERVICEAPRV_MST WHERE SERVICEAPRV_NO=:SERVICEAPRV_NO))", nativeQuery = true)
    public void delete(@Param("SERVICEAPRV_NO") Long serviceAprvNo);
    
    @Modifying
    @Query(value = "DELETE FROM HR_SERVICE_USER  WHERE SERVICEAPRVDTL_NO=:SERVICEAPRVDTL_NO", nativeQuery = true)
    public void deleteUserService(@Param("SERVICEAPRVDTL_NO") Long servicePrvDtlNo);
}
