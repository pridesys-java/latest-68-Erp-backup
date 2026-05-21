package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlCustomerRepo extends JpaRepository<SlCustomer, Long>{
	
}