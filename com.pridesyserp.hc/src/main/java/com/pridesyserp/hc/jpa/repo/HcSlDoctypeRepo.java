package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.SlDoctype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSlDoctypeRepo extends JpaRepository<SlDoctype, Long> {

}