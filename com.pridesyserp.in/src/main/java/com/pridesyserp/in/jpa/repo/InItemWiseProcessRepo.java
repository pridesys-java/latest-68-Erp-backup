package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemWiseProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemWiseProcessRepo extends JpaRepository<InItemWiseProcess, Long> {

}