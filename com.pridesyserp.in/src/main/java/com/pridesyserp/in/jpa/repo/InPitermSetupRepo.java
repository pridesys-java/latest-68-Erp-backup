package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPitermSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPitermSetupRepo extends JpaRepository<InPitermSetup, Long> {
}