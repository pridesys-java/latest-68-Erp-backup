package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndRequisitiondtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndRequisitiondtlRepo extends JpaRepository<SlIndRequisitiondtl, Long> {

}