package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlDiscountPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlDiscountPolicyRepo extends JpaRepository<SlDiscountPolicy, Long> {

}
