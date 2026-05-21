
package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.InItemConsumption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
public interface HcInItemConsumptionRepo extends JpaRepository<InItemConsumption, Long> {

}
