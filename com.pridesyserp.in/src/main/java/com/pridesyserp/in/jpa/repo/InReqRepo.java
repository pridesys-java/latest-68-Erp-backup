package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InReqRepo extends JpaRepository<InReq, Long> {

}