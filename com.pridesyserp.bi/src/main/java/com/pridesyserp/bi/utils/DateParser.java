package com.pridesyserp.bi.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.springframework.stereotype.Component;

/**
 *
 * @author khirul
 */
@Component
public class DateParser {

	public static final String REPORT_DATE_FORMAT = "dd-MMM-YY HH:mm:ss";

	private static final String DATE_PATTERN = "dd/MM/yyyy";

	public static String getCurrentDate(String format) {
		SimpleDateFormat sdf = new SimpleDateFormat(format);
		Date date = new Date();
		return sdf.format(date);
	}

	public static String getMinDate(int monthOfYear, int year) {
		Calendar calender = Calendar.getInstance();
		calender.clear();
		calender.set(Calendar.MONTH, monthOfYear - 1);
		calender.set(Calendar.YEAR, year);
		return (new SimpleDateFormat(DATE_PATTERN)).format(calender.getTime());
	}

	public static String getMaxDate(int monthOfYear, int year) {
		Calendar calender = Calendar.getInstance();
		calender.clear();
		calender.set(Calendar.MONTH, monthOfYear - 1);
		calender.set(Calendar.YEAR, year);
		calender.set(Calendar.DAY_OF_MONTH, calender.getActualMaximum(Calendar.DAY_OF_MONTH));
		return (new SimpleDateFormat(DATE_PATTERN)).format(calender.getTime());
	}

	public static String getMaxDate(String startMonth) {
		Integer[] monthAndYear = splitMonth(startMonth);
		return getMaxDate(monthAndYear[0], monthAndYear[1]);
	}

	public static String getMinDate(String endMonth) {
		Integer[] monthAndYear = splitMonth(endMonth);
		return getMinDate(monthAndYear[0], monthAndYear[1]);
	}

	private static Integer[] splitMonth(String month) {
		Integer data[] = new Integer[2];
		String monthAndYear[] = month.split("/");
		data[0] = Integer.parseInt(monthAndYear[0]);
		data[1] = Integer.parseInt(monthAndYear[1]);
		return data;
	}
}
