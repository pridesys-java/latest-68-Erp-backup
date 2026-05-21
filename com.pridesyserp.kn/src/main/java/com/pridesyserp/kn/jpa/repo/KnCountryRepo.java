package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrCountry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnCountryRepo extends JpaRepository<GrCountry, Long>{}