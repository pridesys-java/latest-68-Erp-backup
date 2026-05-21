
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalBenefitMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 10, 2022
 */
@Repository
public interface HrSalBenefitMstRepo extends JpaRepository<HrSalBenefitMst, Long>{
    
}
