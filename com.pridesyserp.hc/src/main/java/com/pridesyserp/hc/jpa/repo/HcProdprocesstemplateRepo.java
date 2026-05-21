package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrProdprocesstemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcProdprocesstemplateRepo extends JpaRepository<PrProdprocesstemplate, Long> {

}