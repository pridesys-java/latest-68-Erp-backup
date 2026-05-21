package com.pridesyserp.mk.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.mk.jpa.entity.MkOrgProjCat;

@Repository
public interface MkOrgProjCatRepo extends JpaRepository<MkOrgProjCat, Long> {

}