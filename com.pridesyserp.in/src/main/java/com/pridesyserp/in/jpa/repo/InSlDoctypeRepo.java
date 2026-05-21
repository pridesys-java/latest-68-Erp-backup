package com.pridesyserp.in.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InSlDoctype;

@Repository
public interface InSlDoctypeRepo extends JpaRepository<InSlDoctype, Long> {
}