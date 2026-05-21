package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcOrderRepo extends JpaRepository<HcOrder, Long> {

}