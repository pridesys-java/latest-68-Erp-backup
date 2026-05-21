package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InCsSupplierTerms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InCsSupplierTermsRepo extends JpaRepository<InCsSupplierTerms, Long> {
}
