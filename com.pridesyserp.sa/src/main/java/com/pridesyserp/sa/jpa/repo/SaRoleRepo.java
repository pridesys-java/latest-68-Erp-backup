package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface SaRoleRepo extends JpaRepository<SaRole, Long>{}