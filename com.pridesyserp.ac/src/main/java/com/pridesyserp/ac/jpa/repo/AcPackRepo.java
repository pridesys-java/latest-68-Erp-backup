package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.InPack;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcPackRepo extends JpaRepository<InPack, Long> {
}
