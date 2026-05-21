package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrArtFloorPriv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnArtFloorPrivRepo extends JpaRepository<GrArtFloorPriv, Long>{}