package com.pridesyserp.ac.service;

import java.util.Map;

/**
 * @author Md. Meher Dewan
 */

public interface AC1126Service {
	Map<String, Object> saveVoucher(Map<String, Object> request);
    boolean deleteVoucher(Long id);
    boolean deleteVoucherDtl(Long dtlId);
}
