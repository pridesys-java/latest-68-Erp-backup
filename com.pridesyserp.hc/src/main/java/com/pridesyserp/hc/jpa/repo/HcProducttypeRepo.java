package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcProducttype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcProducttypeRepo extends JpaRepository<HcProducttype, Long> {

}