package com.pridesyserp.ba.jpa.repo;

import com.pridesyserp.ba.jpa.entity.BaDeshboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface BaDeshboardRepo extends JpaRepository<BaDeshboard, Long>{
    
    @Modifying
    @Query(value = "select SOURCE from BA_DESHBOARD where BOARD_NO=:BOARD_NO",nativeQuery = true)
    void getSource(@Param("BOARD_NO") Long BOARD_NO);

    @Modifying
    @Query(name = "update BA_DESHBOARD t set t.SOURCE =:SOURCE  where BOARD_NO=:BOARD_NO",nativeQuery = true)
    void updateSource(@Param("BOARD_NO") Long BOARD_NO , @Param("SOURCE") String SOURCE);
}