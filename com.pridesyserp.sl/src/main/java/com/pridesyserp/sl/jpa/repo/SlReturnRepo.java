package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlReturn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface SlReturnRepo extends JpaRepository<SlReturn, Long>{}