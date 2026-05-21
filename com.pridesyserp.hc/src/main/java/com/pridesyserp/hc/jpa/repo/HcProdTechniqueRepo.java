package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcProdTechnique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcProdTechniqueRepo extends JpaRepository<HcProdTechnique, Long> {

}