/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.rnd.jpa.dao;

import com.pridesyserp.rnd.jpa.model.JubaTestItemDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author juba
 */
@Repository
public interface JubaTestItemDtlRepo extends JpaRepository<JubaTestItemDtl, Long>{
    
    
     @Modifying
     @Query(value = "delete from JUBA_TEST_ITEM_DTL b where b.TEST_NO=:TEST_NO",nativeQuery = true)
     public void deleteaa(@Param("TEST_NO") Long TEST_NO);
}
