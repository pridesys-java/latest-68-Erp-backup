
package com.pridesyserp.bm.jpa.repo;

import com.pridesyserp.bm.jpa.entity.SaCurrency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BmSaCurrencyRepo extends JpaRepository<SaCurrency, Long>{} 
