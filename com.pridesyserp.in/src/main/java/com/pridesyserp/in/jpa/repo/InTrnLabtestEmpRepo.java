
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InTrnLabtestEmp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuanul
 */
@Repository
public interface InTrnLabtestEmpRepo extends JpaRepository<InTrnLabtestEmp, Long>{
    
}
