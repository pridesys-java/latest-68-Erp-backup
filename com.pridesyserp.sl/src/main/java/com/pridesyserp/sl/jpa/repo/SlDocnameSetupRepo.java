package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlDocnameSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlDocnameSetupRepo extends JpaRepository<SlDocnameSetup, Long> {

}