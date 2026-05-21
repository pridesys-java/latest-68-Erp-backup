
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturnExternal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface HrEmpTaxreturnExternalRepo extends JpaRepository<HrEmpTaxreturnExternal, Long>{
    
}
