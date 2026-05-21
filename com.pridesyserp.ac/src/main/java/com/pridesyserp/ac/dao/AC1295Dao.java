package com.pridesyserp.ac.dao;

import java.sql.Date;

import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher dewan
 */

@Repository
public interface AC1295Dao {
	String generateEftScheduleId(Date eftScheduleDate);
}
