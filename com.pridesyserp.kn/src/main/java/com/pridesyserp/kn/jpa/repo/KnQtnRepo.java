package com.pridesyserp.kn.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pridesyserp.kn.jpa.entity.GrQtn;

@Repository
public interface KnQtnRepo extends JpaRepository<GrQtn, Long>{}
