package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrMachinefg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrMachinefgRepo extends JpaRepository<PrMachinefg, Long> {

}