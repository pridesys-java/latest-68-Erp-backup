package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrBookingterms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface GrBookingtermsRepo extends JpaRepository<GrBookingterms, Long>{}