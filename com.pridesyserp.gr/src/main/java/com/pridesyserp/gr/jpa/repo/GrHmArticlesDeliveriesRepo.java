package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmArticlesDeliveries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmArticlesDeliveriesRepo extends JpaRepository<GrHmArticlesDeliveries, Long> {

	@Query(value = " SELECT S_GR_HM_ARTICLE_DELIVERIES.NEXTVAL  FROM DUAL ", nativeQuery = true)
	Long getPrimaryKey();

}