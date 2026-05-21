package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeaveAdvPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrLeaveAdvPriorityRepo extends JpaRepository<HrLeaveAdvPriority, Long>{

 

}

