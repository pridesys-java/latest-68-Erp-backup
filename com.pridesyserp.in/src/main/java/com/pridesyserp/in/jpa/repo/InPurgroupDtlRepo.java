package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurgroupDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurgroupDtlRepo extends JpaRepository<InPurgroupDtl, Long> {

}
