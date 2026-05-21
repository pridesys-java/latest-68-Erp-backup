package com.pridesyserp.gr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.gr.jpa.entity.InItemsrl;

@Repository
public interface GrInItemsrlRepo extends JpaRepository<InItemsrl, Long> {

}
