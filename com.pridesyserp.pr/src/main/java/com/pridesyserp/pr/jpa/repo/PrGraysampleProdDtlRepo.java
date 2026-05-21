package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrGraysampleProdDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrGraysampleProdDtlRepo extends JpaRepository<PrGraysampleProdDtl, Long> {

}