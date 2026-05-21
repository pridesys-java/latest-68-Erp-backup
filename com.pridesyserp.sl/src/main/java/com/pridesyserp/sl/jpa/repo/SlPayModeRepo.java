package com.pridesyserp.sl.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.sl.jpa.entity.SlPayMode;

@Repository
public interface SlPayModeRepo extends JpaRepository<SlPayMode, Long> {

}
