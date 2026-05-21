
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrBuRepo extends JpaRepository<HrBu, Long>{}