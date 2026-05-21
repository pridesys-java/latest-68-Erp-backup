package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrBookingRepo extends JpaRepository<GrBooking, Long> {

	@Query(value = "SELECT TO_CHAR(SYSDATE,'YYMMDDHHMI') AS ID FROM DUAL", nativeQuery = true)
	public String getId();

}