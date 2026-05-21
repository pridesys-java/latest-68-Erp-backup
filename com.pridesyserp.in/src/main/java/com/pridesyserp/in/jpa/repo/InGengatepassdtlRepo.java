package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InGengatepassdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InGengatepassdtlRepo extends JpaRepository<InGengatepassdtl, Long>{
    @Modifying
    @Query(value = "DELETE FROM IN_GENGATEPASSDtl  WHERE GENGATEPASS_NO=:GENGATEPASS_NO", nativeQuery = true)
    public void delete(@Param("GENGATEPASS_NO") Long genGatePassNo);
    
    @Modifying
    @Query(value = " UPDATE SA_USER\n"
            + "                 SET PAGE_SIZE  = :PAGE_SIZE,\n"
            + "            THEME =:THEME \n"
            + "            WHERE USER_NO=:USER_NO", nativeQuery = true)
    public void update(@Param("PAGE_SIZE") String pageSize,@Param("THEME") String theme,
            @Param("USER_NO") Long userNo);
    
}