package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmDeliveries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmDeliveriesRepo extends JpaRepository<GrHmDeliveries, Long> {

	@Query(value = " SELECT S_GR_HM_DELIVERIES.NEXTVAL  FROM DUAL ", nativeQuery = true)
	Long getPrimaryKey();

}