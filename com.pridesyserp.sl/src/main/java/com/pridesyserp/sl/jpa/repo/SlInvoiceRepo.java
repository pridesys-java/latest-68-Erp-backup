package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlInvoice;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlInvoiceRepo extends JpaRepository<SlInvoice, Long> {
	@Modifying
	@Query(value = "UPDATE SL_INVOICE SET APPROVE_BY = :APPROVE_BY, APPROVE_DATE = :APPROVE_DATE WHERE SI_NO = :SI_NO", nativeQuery = true)
	public void updateSlInvoice(@Param("APPROVE_BY") Long approvedBy, @Param("APPROVE_DATE") Date approvDate,
			@Param("SI_NO") Long slNo);

	@Modifying
	@Query(value = "UPDATE SL_INVOICE SET APPROVE_BY = NULL, APPROVE_DATE = NULL WHERE SI_NO = :SI_NO", nativeQuery = true)
	public void update(@Param("SI_NO") Long slNo);
}