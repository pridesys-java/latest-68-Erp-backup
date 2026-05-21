package com.pridesyserp.ac.service;

import java.util.List;
import com.pridesyserp.ac.jpa.entity.FaInItemsrl;
import com.pridesyserp.ac.jpa.entity.FaInTrn;

public interface FA1009Service {
	FaInTrn inTrnSingle(FaInTrn data);

	List<FaInItemsrl> inItemsrlList(List<FaInItemsrl> data);
}
