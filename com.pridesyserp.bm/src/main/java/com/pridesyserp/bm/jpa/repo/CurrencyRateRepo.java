
package com.pridesyserp.bm.jpa.repo;

import com.pridesyserp.bm.jpa.entity.BmCurrencyRate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRateRepo extends JpaRepository<BmCurrencyRate, Long>{} 
