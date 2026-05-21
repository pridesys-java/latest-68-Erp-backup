package com.pridesyserp.ac.service;

import java.util.List;

import com.pridesyserp.ac.jpa.entity.AcBudgettransfer;

/**
 *
 * @author Md. Meher Dewan
 */

public interface AC1058Service {
	List<AcBudgettransfer> saveBudgettransfer(List<AcBudgettransfer> data);

	boolean deleteBudgettransfer(Long id);
}
