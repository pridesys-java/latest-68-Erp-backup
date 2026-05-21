package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InStoreitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrStoreitemRepo extends JpaRepository<InStoreitem, Long>{}