package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAppInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on 09-Oct-22
 */

@Repository
public interface HrAttnpoldtllvRepo extends JpaRepository<HrAppInfo, Long>{}