package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.InItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnItemRepo extends JpaRepository<InItem, Long>{}