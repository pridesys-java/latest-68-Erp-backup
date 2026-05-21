package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcInvoicedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInvoicedtlRepo extends JpaRepository<HcInvoicedtl, Long> {

}