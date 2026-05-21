package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InTrn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InTrnRepo extends JpaRepository<InTrn, Long> {

    @Modifying
    @Query(value = "	UPDATE IN_TRN\n"
            + "	SET SS_MODIFIER = :SS_MODIFIER, \n"
            + "	    SS_MODIFIED_ON = :SS_MODIFIED_ON, \n"
            + "	    SS_OG_NO = :SS_OG_NO, 	    \n"
            + "	    DESCR = :DESCR, \n"
            + "	    COST_NO = :COST_NO\n"
            + "	WHERE TRN_NO 	= :POST_TRN_NO", nativeQuery = true)
    public void updateTrn(@Param("POST_TRN_NO") Long postTrnNo, @Param("COST_NO") Long costNo,
            @Param("DESCR") String descr, @Param("SS_OG_NO") Long ssOgNo,
            @Param("SS_MODIFIED_ON") String modifiedon, @Param("SS_MODIFIER") Long modifierNo);
    
    @Modifying
    @Query(value = "DELETE FROM IN_TRN  WHERE TRN_NO=:TRN_NO", nativeQuery = true)
    public void deleteMaster(@Param("TRN_NO") Long trnNo);
    
    @Query(value = "SELECT TRN_NO FROM ( SELECT TRN_NO FROM IN_TRN WHERE REF_TRN_NO = :trnNo  ) WHERE ROWNUM = 1", nativeQuery = true)
	public Long getTrnNoByRefTrnNo(@Param("trnNo") Long trnNo);

	@Query(value = "SELECT TRN_ID FROM ( SELECT TRN_ID FROM IN_TRN WHERE TRN_NO = :TRN_NO  ) WHERE ROWNUM = 1", nativeQuery = true)
	public String getTrnIdByRefTrnNo(@Param("TRN_NO") Long trnNo);

	@Query(value = "SELECT F_SEQUENCE('S_IN_TRANSACTION') AS TRN_ID FROM DUAL", nativeQuery = true)
	public String generateReceiveId();
}
