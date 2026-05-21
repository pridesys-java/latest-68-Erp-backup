package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCustTypePriceDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlCustTypePriceDtlRepo extends JpaRepository<SlCustTypePriceDtl, Long> {

}