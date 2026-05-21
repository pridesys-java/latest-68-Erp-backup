package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlServiceRepo extends JpaRepository<SlService, Long> {

}