package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCustomerPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlCustomerPriceRepo extends JpaRepository<SlCustomerPrice, Long> {

}