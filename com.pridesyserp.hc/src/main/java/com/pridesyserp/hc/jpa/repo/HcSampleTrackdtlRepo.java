package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcSampleTrackdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSampleTrackdtlRepo extends JpaRepository<HcSampleTrackdtl, Long> {

}