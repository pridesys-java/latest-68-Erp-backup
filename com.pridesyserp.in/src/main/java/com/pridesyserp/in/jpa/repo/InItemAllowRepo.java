package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemAllow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemAllowRepo extends JpaRepository<InItemAllow, Long> {

}