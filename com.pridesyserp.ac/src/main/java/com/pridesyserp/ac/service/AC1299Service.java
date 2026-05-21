package com.pridesyserp.ac.service;

import java.util.Map;

/**
 * @author Md. Meher Dewan
 */

public interface AC1299Service {
	Map<String, Object> savePaymentAdvice(Map<String, Object> request);

	boolean deletePaymentAdvice(Long id);

	boolean deletePaymentAdviceDtl(Long dtlId);
}
