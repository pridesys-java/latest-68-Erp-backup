package com.pridesyserp.sa.common;

import org.springframework.stereotype.Service;
import java.sql.Date;
import java.util.List;

@Service
public class DateRangeChecker<T extends DateRange> {

	public boolean checkDateRange(List<T> listData) {
		for (T t : listData) {
			Date toDate = t.getToDate();
			Date fromDate = t.getFromDate();

			if (toDate.before(fromDate)) {
				return false;
			}
		}
		return true;
	}
}
