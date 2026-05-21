package com.pridesyserp.ac.service;

import java.util.Map;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
public interface AC1300Service {
	Map saveApproval(Map<String, Object> jsonRequest);
}
