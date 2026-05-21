package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.SlAgency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSlAgencyRepo extends JpaRepository<SlAgency, Long> {

}