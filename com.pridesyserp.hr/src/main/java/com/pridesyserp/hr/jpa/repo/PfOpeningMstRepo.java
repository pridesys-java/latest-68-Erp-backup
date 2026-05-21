
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.PfOpeningMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface PfOpeningMstRepo extends JpaRepository<PfOpeningMst, Long>{

}
