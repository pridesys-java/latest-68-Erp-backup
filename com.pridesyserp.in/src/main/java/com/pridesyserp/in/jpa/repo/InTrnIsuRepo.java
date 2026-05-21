package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InTrnIsu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InTrnIsuRepo extends JpaRepository<InTrnIsu, Long> {
	@Query(value = " SELECT * FROM IN_TRN WHERE REF_TRN_NO = :TRN_NO ", nativeQuery = true)
	InTrnIsu getInTrnByRefTrnNo(@Param("TRN_NO") Long trnNo);

	@Query(value = " SELECT S_IN_TRN.NEXTVAL FROM DUAL ", nativeQuery = true)
	Long getInTrnPK();

}
