package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcBuyerstyle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcBuyerstyleRepo extends JpaRepository<HcBuyerstyle, Long> {

}