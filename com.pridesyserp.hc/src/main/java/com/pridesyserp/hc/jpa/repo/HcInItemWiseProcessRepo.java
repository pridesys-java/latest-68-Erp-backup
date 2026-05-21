package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.InItemWiseProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInItemWiseProcessRepo extends JpaRepository<InItemWiseProcess, Long> {

}