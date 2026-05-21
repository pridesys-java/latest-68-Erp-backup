package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.KnGrBookingmanual;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface KnBookingmanualRepo extends JpaRepository<KnGrBookingmanual, Long> {
	
	@Query(value = "SELECT * FROM GR_BOOKINGMANUAL WHERE BOOKING_NO=:BOOKING_NO", nativeQuery = true)
	List<KnGrBookingmanual> existsByBookingNo(@Param("BOOKING_NO") Long BOOKING_NO);
	
}