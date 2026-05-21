package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlDcDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlDcDtlRepo extends JpaRepository<SlDcDtl, Long> {

}