package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.SlOthercondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSlOtherconditionRepo extends JpaRepository<SlOthercondition, Long> {

}