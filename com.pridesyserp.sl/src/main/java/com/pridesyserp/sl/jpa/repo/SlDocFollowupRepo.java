package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlDocFollowup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlDocFollowupRepo extends JpaRepository<SlDocFollowup, Long> {

}
