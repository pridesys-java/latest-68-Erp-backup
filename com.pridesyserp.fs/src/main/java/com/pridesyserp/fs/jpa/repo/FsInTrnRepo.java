package com.pridesyserp.fs.jpa.repo;

import java.util.List;
import java.util.Map;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.pridesyserp.fs.jpa.entity.InTrn;

@Repository
public interface FsInTrnRepo extends JpaRepository<InTrn, Long> {

	@Query(value = " SELECT SALES_TYPE SALES_TYPE_NAME,SALES_TYPE,SALES_TYPE_NO,SALES_TYPE_SHORT,0 PROVISION_VOUCHER_FLAG FROM SL_SALES_TYPE WHERE FAIRSHOP_FLAG = 1 AND SALES_TYPE_NO IN (1, 2) ORDER BY SALES_TYPE_NO ", nativeQuery = true)
	public List<Map> getSlSalesType();
}