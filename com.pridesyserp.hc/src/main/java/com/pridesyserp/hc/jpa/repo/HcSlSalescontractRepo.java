package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.SlSalescontract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface HcSlSalescontractRepo extends JpaRepository<SlSalescontract, Long> {
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM SL_SALESCONTRACT WHERE CONTRACT_NO=:CONTRACT_NO", nativeQuery = true)
	public void delete(@Param("CONTRACT_NO") Long contractNo);
}