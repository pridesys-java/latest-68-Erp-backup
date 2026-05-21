package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlSalescontract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SlSalescontractRepo extends JpaRepository<SlSalescontract, Long> {

	@Modifying
	@Transactional
	@Query(value = "DELETE FROM SL_SALESCONTRACT WHERE CONTRACT_NO=:CONTRACT_NO", nativeQuery = true)
	public void delete(@Param("CONTRACT_NO") Long contractNo);

}