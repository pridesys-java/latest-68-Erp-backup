package com.pridesyserp.mk.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.mk.jpa.entity.MkProjectsparticipator;

@Repository
public interface MkProjectsparticipatorRepo extends JpaRepository<MkProjectsparticipator, Long> {

}