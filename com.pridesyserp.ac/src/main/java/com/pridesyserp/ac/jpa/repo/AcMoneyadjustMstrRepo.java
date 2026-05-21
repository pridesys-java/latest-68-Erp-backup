package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjustMstr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 *
 * @author Kawshik Banerjee
 */

@Repository
public interface AcMoneyadjustMstrRepo extends JpaRepository<AcMoneyadjustMstr,Long>{
    
}
