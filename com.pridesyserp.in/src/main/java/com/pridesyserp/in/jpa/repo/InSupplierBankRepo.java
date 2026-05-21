package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSupplierBank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InSupplierBankRepo extends JpaRepository<InSupplierBank, Long> {

}