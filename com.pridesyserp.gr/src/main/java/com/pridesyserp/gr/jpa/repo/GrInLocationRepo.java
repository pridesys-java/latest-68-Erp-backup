package com.pridesyserp.gr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.gr.jpa.entity.InLocation;

@Repository
public interface GrInLocationRepo extends JpaRepository<InLocation, Long> {

}
