package com.pridesyserp.ac.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.ac.jpa.entity.FaInTrn;

@Repository
public interface FaInTrnRepoOld extends JpaRepository<FaInTrn, Long> {
}