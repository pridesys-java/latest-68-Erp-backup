package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrProcesstemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcPrProcesstemplateRepo extends JpaRepository<PrProcesstemplate, Long> {

}