package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrBblcduedays;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnBblcduedaysRepo extends JpaRepository<GrBblcduedays, Long>{}