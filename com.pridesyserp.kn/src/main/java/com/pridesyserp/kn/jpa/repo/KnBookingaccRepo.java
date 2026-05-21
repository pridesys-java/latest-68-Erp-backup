package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrBookingacc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnBookingaccRepo extends JpaRepository<GrBookingacc, Long>{}