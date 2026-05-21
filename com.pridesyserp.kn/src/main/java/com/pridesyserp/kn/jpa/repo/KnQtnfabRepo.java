package com.pridesyserp.kn.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.kn.jpa.entity.GrQtnfab;

@Repository
public interface KnQtnfabRepo extends JpaRepository<GrQtnfab, Long> {

}
