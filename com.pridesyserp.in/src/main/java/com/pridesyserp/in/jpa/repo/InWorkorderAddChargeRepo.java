
package com.pridesyserp.in.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InWorkorderAddCharge;

/**
 *
 * @author rajuanul
 */
@Repository
public interface InWorkorderAddChargeRepo extends JpaRepository<InWorkorderAddCharge, Long>{
    
}
