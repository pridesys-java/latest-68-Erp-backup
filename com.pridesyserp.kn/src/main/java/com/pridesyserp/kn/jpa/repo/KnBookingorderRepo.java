package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnBookingorderRepo extends JpaRepository<GrBookingorder, Long>{}