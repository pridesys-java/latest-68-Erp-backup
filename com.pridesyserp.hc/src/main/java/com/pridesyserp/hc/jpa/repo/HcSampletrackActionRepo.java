package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcSampletrackAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSampletrackActionRepo extends JpaRepository<HcSampletrackAction, Long> {

}