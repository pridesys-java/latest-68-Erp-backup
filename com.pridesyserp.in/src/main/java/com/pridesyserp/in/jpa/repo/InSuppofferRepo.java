package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSuppoffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InSuppofferRepo extends JpaRepository<InSuppoffer, Long> {
}
