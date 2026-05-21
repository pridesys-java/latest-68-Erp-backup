package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItem;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InItemRepo extends JpaRepository<InItem, Long>{
	
	@Query(value = " SELECT ITEM_ID, NVL (LVL_NO, 0) + 1 LVL_NO, DESCR, UOM_NO, SRL_FLAG FROM IN_ITEM WHERE ITEM_NO = :SUBITEM_OF ", nativeQuery = true)
	public Map getValueBySubitemOf(@Param("SUBITEM_OF") Long subItemOf);
}