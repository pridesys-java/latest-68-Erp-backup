package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrAllowBookcompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnAllowBookcompanyRepo extends JpaRepository<GrAllowBookcompany, Long>{}