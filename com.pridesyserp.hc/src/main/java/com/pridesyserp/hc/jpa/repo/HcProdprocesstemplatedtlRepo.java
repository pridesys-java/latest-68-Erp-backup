package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrProdprocesstemplatedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcProdprocesstemplatedtlRepo extends JpaRepository<PrProdprocesstemplatedtl, Long> {

}