package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrAtrworkComPriv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnAtrworkComPrivRepo extends JpaRepository<GrAtrworkComPriv, Long>{}