package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlRealizationsetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlRealizationsetupRepo extends JpaRepository<SlRealizationsetup, Long> {

}