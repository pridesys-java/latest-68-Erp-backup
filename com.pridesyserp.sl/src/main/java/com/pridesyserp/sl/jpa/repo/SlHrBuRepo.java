package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlHrBu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlHrBuRepo extends JpaRepository<SlHrBu, Long> {

}