package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrServicesMst;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrServicesMstRepo extends JpaRepository<HrServicesMst, Long>{}