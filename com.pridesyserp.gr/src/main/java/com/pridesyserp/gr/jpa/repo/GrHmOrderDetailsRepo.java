package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmOrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmOrderDetailsRepo extends JpaRepository<GrHmOrderDetails, Long> {
	@Query(value = " SELECT S_GR_HM_ORDER_DETAILS.NEXTVAL FROM DUAL ", nativeQuery = true)
	Long getPrimaryKey();
}