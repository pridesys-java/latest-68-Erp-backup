package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmOrderListTemp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmOrderListRepo extends JpaRepository<GrHmOrderListTemp, Long> {

	@Query(value = " SELECT S_GR_HM_ORDER_LIST.NEXTVAL FROM DUAL ", nativeQuery = true)
	Long getGrHmOrderListPk();

}