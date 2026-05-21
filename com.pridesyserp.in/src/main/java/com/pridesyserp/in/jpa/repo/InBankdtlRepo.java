package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InBankdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InBankdtlRepo extends JpaRepository<InBankdtl, Long> {

}