package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlBillcollection;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
@Repository
public interface SlBillcollectionRepo extends JpaRepository<SlBillcollection, Long>{
     
}