package com.pridesyserp.fa.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.fa.jpa.entity.FaInTrn;

@Repository
public interface FaInTrnRepo extends JpaRepository<FaInTrn, Long> {

}