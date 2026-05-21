package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEditorSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEditorSourceRepo extends JpaRepository<HrEditorSource, Long> {

}