package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository(value = "hrItemRepo")
public interface GrHrItemRepo extends JpaRepository<InItem, Long>{}