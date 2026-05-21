package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndRequisitionRepo extends JpaRepository<SlIndRequisition, Long> {

}