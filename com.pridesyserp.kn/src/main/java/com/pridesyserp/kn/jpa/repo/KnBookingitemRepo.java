package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrBookingitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnBookingitemRepo extends JpaRepository<GrBookingitem, Long>{}