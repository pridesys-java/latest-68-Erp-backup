package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InMcAccountsSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InMcAccountsSetupRepo extends JpaRepository<InMcAccountsSetup, Long> {

}
