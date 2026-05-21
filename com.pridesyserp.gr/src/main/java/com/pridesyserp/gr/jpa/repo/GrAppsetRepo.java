package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrAppset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrAppsetRepo extends JpaRepository<GrAppset, Long> {

}