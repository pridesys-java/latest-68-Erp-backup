package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrBookingaccdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface KnBookingaccdtlRepo extends JpaRepository<GrBookingaccdtl, Long>{}