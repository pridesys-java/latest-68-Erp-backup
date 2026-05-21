package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrBookingacc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface GrBookingaccRepo extends JpaRepository<GrBookingacc, Long>{}