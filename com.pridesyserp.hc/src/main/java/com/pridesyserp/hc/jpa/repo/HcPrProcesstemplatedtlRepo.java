package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrProcesstemplatedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcPrProcesstemplatedtlRepo extends JpaRepository<PrProcesstemplatedtl, Long> {

}