package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InCsdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InCsdtlRepo extends JpaRepository<InCsdtl, Long> {

}