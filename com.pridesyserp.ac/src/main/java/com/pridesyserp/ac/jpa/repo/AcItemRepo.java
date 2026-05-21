package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcInItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcItemRepo extends JpaRepository<AcInItem, Long>{}