
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaBmPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SaBmPeriodRepo extends JpaRepository <SaBmPeriod, Long> {} 

