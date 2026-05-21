package com.pridesyserp.ac.dao;

import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher dewan
 */

@Repository
public interface AC1291Dao {
	Map saveApproval(Map<String, Object> jsonRequest);
}
