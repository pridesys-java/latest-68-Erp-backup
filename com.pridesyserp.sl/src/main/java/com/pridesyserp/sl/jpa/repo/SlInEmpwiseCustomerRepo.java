package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlInEmpwiseCustomer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlInEmpwiseCustomerRepo extends JpaRepository<SlInEmpwiseCustomer, Long>{
	
}