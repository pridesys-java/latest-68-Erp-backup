package com.pridesyserp.hc.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.hc.jpa.entity.PrProdProcess;

@Repository
public interface HcProdProcessRepo extends JpaRepository<PrProdProcess, Long> {

}