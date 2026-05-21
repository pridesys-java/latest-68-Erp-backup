
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.SlBillcollectionDist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcSlBillcollectionDistRepo extends JpaRepository<SlBillcollectionDist, Long> {

}
