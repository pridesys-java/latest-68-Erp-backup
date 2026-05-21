package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemAttributeRepo extends JpaRepository<InItemAttribute, Long> {
}