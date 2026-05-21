package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.KnArtworksubtype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnArtworksubtypeRepo extends JpaRepository<KnArtworksubtype, Long>{}