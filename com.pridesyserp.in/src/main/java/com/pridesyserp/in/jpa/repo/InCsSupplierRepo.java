package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InCsSupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InCsSupplierRepo extends JpaRepository<InCsSupplier, Long> {

}