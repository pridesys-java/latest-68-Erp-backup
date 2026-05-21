package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLcCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InLcCostRepo extends JpaRepository<InLcCost, Long> {

}