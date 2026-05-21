
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemConsumption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
public interface InItemConsumptionRepo extends JpaRepository<InItemConsumption, Long> {

}
