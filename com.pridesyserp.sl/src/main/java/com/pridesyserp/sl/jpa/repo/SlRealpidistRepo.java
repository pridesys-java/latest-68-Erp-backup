package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlRealpidist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlRealpidistRepo extends JpaRepository<SlRealpidist, Long> {

    @Modifying
    @Query(value = "DELETE SL_TRAN\n"
            + "WHERE DOC_NO = :REALPIDIST_NO\n"
            + "  AND DOC_TYPE='RL'", nativeQuery = true)
    public void deleteSlTran(@Param("REALPIDIST_NO") Long negoNo);
    
    
    @Modifying
    @Query(value = "DELETE FROM SL_REALPIDIST  WHERE REALPIDIST_NO=:REALPIDIST_NO", nativeQuery = true)
    public void delete(@Param("REALPIDIST_NO") Long realPdistNo);
}
