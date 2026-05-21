package com.pridesyserp.kn.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pridesyserp.kn.jpa.entity.KnDemand;

public interface KnDemandRepo extends JpaRepository<KnDemand, Long>{}