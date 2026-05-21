package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.InStoreitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnStoreitemRepo extends JpaRepository<InStoreitem, Long>{}