package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrItemRepo extends JpaRepository<InItem, Long>{}