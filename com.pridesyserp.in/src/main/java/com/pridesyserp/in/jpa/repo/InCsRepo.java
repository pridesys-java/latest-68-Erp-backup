package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InCs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface InCsRepo extends JpaRepository<InCs, Long> {

}