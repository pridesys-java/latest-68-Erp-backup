
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSlDeliveryChallan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InSlDeliveryChallanRepo extends JpaRepository<InSlDeliveryChallan, Long>{
    
}
