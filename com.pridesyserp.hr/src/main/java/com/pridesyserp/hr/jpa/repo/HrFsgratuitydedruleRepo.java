package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFsgratuitydedrule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrFsgratuitydedruleRepo extends JpaRepository<HrFsgratuitydedrule, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_FSGRATUITYDEDRULE  WHERE FS_NO=:FS_NO", nativeQuery = true)
    public void delete(@Param("FS_NO") Long EMP_NO);

}
