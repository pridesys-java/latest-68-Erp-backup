package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInvoiceRepo extends JpaRepository<HcInvoice, Long> {

}