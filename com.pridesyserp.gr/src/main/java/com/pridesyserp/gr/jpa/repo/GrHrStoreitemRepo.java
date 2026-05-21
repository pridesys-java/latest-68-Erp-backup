package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InStoreitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository(value = "hrStoreItemRepo")
public interface GrHrStoreitemRepo extends JpaRepository<InStoreitem, Long>{}