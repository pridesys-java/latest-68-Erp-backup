package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.SlSalescontract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrSlSalescontractRepo extends JpaRepository<SlSalescontract, Long>{
	
}