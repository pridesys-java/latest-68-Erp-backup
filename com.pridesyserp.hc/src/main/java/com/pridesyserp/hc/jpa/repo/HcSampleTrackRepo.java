package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcSampleTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSampleTrackRepo extends JpaRepository<HcSampleTrack, Long> {

}