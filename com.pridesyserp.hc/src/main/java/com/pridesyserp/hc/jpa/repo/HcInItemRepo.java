package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.InItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInItemRepo extends JpaRepository<InItem, Long> {

}