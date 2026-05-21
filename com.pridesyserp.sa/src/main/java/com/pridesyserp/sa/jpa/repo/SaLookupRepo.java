
package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaLookup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaLookupRepo extends JpaRepository<SaLookup, Long>{} 