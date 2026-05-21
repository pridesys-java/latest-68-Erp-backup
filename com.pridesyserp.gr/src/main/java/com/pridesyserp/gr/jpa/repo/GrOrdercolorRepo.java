package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrOrdercolor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface GrOrdercolorRepo extends JpaRepository<GrOrdercolor, Long>{}