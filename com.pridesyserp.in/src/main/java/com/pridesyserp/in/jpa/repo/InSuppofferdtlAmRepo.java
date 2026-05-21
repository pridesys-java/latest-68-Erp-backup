package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSuppofferdtlAm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InSuppofferdtlAmRepo extends JpaRepository<InSuppofferdtlAm, Long> {
	
}