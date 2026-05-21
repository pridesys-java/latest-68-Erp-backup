package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcInvoiceaddicol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInvoiceaddicolRepo extends JpaRepository<HcInvoiceaddicol, Long> {

}