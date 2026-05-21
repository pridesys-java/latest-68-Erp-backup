package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrGraysampleProd;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrGraysampleProdRepo extends JpaRepository<PrGraysampleProd, Long> {

}