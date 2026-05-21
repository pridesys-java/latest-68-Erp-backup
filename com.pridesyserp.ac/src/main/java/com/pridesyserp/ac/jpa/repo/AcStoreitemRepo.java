package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcInStoreitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcStoreitemRepo extends JpaRepository<AcInStoreitem, Long>{}