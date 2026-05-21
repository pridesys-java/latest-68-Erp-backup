package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrItemreturn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrItemreturnRepo extends JpaRepository<GrItemreturn, Long> {

}