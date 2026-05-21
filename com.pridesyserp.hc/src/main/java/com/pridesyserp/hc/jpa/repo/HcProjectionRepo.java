package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcProjectionRepo extends JpaRepository<HcProjection, Long> {

}