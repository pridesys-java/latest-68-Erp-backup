/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaAppPrivilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Repository
public interface SaAppPrivilegeRepo extends JpaRepository<SaAppPrivilege, Long>{
    @Modifying
    @Query(value = "DELETE FROM SA_APPPRIVILEGE WHERE APPSETDTL_NO=:APPSETDTL_NO", nativeQuery = true)
    public void delete(@Param("APPSETDTL_NO") Long appsetdtlNo); 
}
