package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndTermSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndTermSetupRepo extends JpaRepository<SlIndTermSetup, Long> {

}