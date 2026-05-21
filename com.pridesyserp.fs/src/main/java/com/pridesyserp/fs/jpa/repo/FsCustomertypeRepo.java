package com.pridesyserp.fs.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.fs.jpa.entity.SlFairshoopCustomertype;

@Repository
public interface FsCustomertypeRepo extends JpaRepository<SlFairshoopCustomertype, Long> {

}