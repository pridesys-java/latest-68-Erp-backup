package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemWeavingAllow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemWeavingAllowRepo extends JpaRepository<InItemWeavingAllow, Long> {

}