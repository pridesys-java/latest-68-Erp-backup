package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrArtFloorPriv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface GrArtFloorPrivRepo extends JpaRepository<GrArtFloorPriv, Long>{}