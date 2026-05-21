package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcInvoicediscount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInvoicediscountRepo extends JpaRepository<HcInvoicediscount, Long> {

}