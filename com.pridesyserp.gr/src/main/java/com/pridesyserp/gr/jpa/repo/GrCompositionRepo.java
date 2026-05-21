package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InComposition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrCompositionRepo extends JpaRepository<InComposition, Long>{}