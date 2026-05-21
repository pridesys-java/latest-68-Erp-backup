package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.KnArtworktype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnArtworktypeRepo extends JpaRepository<KnArtworktype, Long>{}