package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlGrpItemDispol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlGrpItemDispolRepo extends JpaRepository<SlGrpItemDispol, Long> {

}
