package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcOrderCountrydtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcOrderCountrydtlRepo extends JpaRepository<HcOrderCountrydtl, Long> {

}