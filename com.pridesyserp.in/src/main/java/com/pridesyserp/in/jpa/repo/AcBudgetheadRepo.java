
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.AcBudgethead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface AcBudgetheadRepo extends JpaRepository<AcBudgethead, Long>{
    
}
