package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InReqStoreuser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InReqStoreuserRepo extends JpaRepository<InReqStoreuser, Long> {

}