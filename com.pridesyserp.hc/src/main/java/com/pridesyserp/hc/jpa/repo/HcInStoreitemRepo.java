package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.InStoreitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcInStoreitemRepo extends JpaRepository<InStoreitem, Long> {

}
