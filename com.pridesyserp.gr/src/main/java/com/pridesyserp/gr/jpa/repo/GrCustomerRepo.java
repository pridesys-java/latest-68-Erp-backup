package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.SlCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrCustomerRepo extends JpaRepository<SlCustomer, Long>{}