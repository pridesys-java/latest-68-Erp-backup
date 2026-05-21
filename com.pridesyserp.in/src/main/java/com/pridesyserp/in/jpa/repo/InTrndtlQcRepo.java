package com.pridesyserp.in.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InTrndtlQc;

@Repository
public interface InTrndtlQcRepo extends JpaRepository<InTrndtlQc, Long> {
}