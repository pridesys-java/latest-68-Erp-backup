/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaBuDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SaBuDtlRepo extends JpaRepository<SaBuDtl, Long>{@Modifying
     @Query(value = "DELETE FROM HR_BUDTL  WHERE BU_NO=:BU_NO",nativeQuery = true)
     public void delete(@Param("BU_NO") Long buNo);


}



