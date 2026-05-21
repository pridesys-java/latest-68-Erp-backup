package com.pridesyserp.kn.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.kn.jpa.entity.GrQtnSize;

@Repository
public interface KnQtnSizeRepo extends JpaRepository<GrQtnSize, Long> {

}
