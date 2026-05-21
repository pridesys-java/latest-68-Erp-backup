package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SaUserRepo extends JpaRepository<SaUser, Long>{
    @Modifying
    @Query(value = "DELETE FROM SA_USER  WHERE INT_EMP_NO=:INT_EMP_NO", nativeQuery = true)
    public void delete(@Param("INT_EMP_NO") Long intlEmpNo);
}