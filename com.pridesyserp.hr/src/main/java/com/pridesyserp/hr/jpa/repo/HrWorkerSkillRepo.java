package com.pridesyserp.hr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.hr.jpa.entity.HrWorkerSkill;

@Repository
public interface HrWorkerSkillRepo extends JpaRepository<HrWorkerSkill, Long> {

}
