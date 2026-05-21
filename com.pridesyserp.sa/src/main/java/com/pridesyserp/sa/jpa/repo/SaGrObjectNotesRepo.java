package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaGrObjectNotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaGrObjectNotesRepo extends JpaRepository<SaGrObjectNotes, Long> {

}