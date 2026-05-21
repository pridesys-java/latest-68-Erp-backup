package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcOrderterms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcOrdertermsRepo extends JpaRepository<HcOrderterms, Long> {

}