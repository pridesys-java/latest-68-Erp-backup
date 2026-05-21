package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcInvoicediscounthead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInvoicediscountheadRepo extends JpaRepository<HcInvoicediscounthead, Long> {

}