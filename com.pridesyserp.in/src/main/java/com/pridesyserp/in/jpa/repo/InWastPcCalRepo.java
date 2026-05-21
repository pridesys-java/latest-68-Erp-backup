package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWastPcCal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InWastPcCalRepo extends JpaRepository<InWastPcCal, Long> {

}