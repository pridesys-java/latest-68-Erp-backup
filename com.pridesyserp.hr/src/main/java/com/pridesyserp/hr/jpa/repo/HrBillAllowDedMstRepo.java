package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBillAllowDedMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Repository
public interface HrBillAllowDedMstRepo extends JpaRepository<HrBillAllowDedMst, Long> {

}
