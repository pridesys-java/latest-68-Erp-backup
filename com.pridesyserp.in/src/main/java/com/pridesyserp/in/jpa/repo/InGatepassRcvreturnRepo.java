package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InGatepassRcvreturn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InGatepassRcvreturnRepo extends JpaRepository<InGatepassRcvreturn, Long> {

}