package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPension;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Repository
public interface HrPensionRepo extends JpaRepository<HrPension, Long> {

}
