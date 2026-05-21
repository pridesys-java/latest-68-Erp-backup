package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWashtear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InWashtearRepo extends JpaRepository<InWashtear, Long> {

}