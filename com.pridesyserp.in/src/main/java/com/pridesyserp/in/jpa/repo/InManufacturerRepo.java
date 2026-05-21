package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InManufacturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InManufacturerRepo extends JpaRepository<InManufacturer, Long> {

}