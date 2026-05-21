package com.pridesyserp.hr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.hr.jpa.entity.HrTrItemTrack;

@Repository
public interface TrItemTrackRepo extends JpaRepository<HrTrItemTrack, Long>{

}
