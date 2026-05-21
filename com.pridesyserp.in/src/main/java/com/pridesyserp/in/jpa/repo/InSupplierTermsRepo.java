package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSupplier;
import com.pridesyserp.in.jpa.entity.InSupplierTerms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InSupplierTermsRepo extends JpaRepository<InSupplierTerms, Long>{
}
