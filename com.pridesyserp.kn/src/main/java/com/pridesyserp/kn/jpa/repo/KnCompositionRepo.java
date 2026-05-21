package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.InComposition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KnCompositionRepo extends JpaRepository<InComposition, Long>{}