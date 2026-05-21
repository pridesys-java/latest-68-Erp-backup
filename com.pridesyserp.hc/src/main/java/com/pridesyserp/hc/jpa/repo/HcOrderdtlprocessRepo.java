package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcOrderdtlprocess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcOrderdtlprocessRepo extends JpaRepository<HcOrderdtlprocess, Long> {

}