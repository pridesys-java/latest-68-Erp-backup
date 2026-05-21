package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.KnArtworkuser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnArtworkuserRepo extends JpaRepository<KnArtworkuser, Long>{}