package com.pridesyserp.fa.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.fa.jpa.entity.FaInItemCategory;

@Repository
public interface FaInItemCategoryRepo extends JpaRepository<FaInItemCategory, Long> {

}