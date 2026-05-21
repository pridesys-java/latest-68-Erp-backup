package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPiterm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPitermRepo extends JpaRepository<InPiterm, Long> {

}
