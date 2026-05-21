package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSaLookupdtl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSaLookupdtlRepo extends JpaRepository<HrSaLookupdtl, Long> {

	@Query(value = "SELECT MAX(LOOKUPDTL_NO)+1 FROM SA_LOOKUPDTL WHERE LOOKUP_NO = :LOOKUP_NO", nativeQuery = true)
	public Long getLookupDtlNoByLookupNo(@Param("LOOKUP_NO") Long lookupNo);
	
	@Modifying
	@Query(value = "DELETE FROM SA_LOOKUPDTL  WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO AND LOOKUP_NO=1001", nativeQuery = true)
	public void delete(@Param("LOOKUPDTL_NO") Long lookupdtlNo);

	@Query(value = "SELECT LOOKUPDTL_NO FROM SA_LOOKUPDTL WHERE UPPER(DTL_NAME) = UPPER(:DTL_NAME)", nativeQuery = true)
	public Long getLookupDtlNoByDtlName(@Param("DTL_NAME") String dtlName);

}