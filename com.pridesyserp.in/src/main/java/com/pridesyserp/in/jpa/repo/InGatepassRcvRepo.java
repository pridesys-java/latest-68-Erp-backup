package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InGatepassRcv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InGatepassRcvRepo extends JpaRepository<InGatepassRcv, Long>{


}