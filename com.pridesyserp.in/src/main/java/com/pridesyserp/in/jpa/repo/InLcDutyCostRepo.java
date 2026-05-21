package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLcDutyCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InLcDutyCostRepo extends JpaRepository<InLcDutyCost, Long> {

}