
package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrAccColorsizeCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnAccColorsizeCodeRepo extends JpaRepository<GrAccColorsizeCode, Long>{}