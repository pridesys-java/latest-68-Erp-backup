
package com.pridesyserp.hr.dao;

import java.util.Map;

/**
 * author Md. Meher Dewan
 */

public interface HR1117Dao extends BaseDao {

	Map getHr1117BusinessUnits();

	Map getGrades();

	Map getShifts();

	Map getEmployeeTypes();

	Map getHrTypes();

	Map getJobType();

	Map getLines();

	Map getJobTytles();

	Map getJoblocations();

	Map getEmployees(Long activeFlag);

	Object getMenuPath(String string);

}
