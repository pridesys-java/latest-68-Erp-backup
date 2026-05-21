/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1116Dao;
import lombok.RequiredArgsConstructor;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan on 20 October 2025
 */

@Repository
@RequiredArgsConstructor
public class HR1116DaoOrcl implements HR1116Dao {

	private final SpRepo spRepo;
	private final JdbcTemplate jdbcTemplate;

	@Override
	public List<Map<String, Object>> getCompanyInfo() {
		Map<String, Object> param = new HashMap<>();
		param.put("P_QUERYOPTIONS", 5);

		List<Map<String, Object>> result = spRepo.callFunctionForList("FG_SA_COMM_COMPANY_INFO", param);

		return result;
	}

	@Override
	public Map<String, Object> getTemplateProps(Long templateNo) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_EDITOR_TEMPLATE_NO", templateNo);

		Map<String, Object> result = spRepo.callFunctionMap("FG_HR1116_EDITOR_TEMPLATE", param);

		return result;
	}

	@Override
	public Map<String, Object> getUserId(Long userNo) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_USER_NO", userNo);
		Map<String, Object> result = spRepo.callFunctionMap("FG_HR1116_EMP_USER_ID", param);

		return result;
	}

	@Override
	public Map<String, Object> getSourcInfo(String sourceNo) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_SOURCE_NO", sourceNo);

		Map<String, Object> result = spRepo.callFunctionMap("FG_HR1116_SOURCE_INFO", param);

		return result;
	}

	@Override
	public Map<String, Object> getTemplateParams(String sourceName, Long empNo) {
		String sql = "SELECT * FROM " + sourceName + " WHERE EMP_NO = ? ";
		List<Map<String, Object>> result = jdbcTemplate.queryForList(sql, empNo);
		if (result != null && result.size() != 0) {
			return result.get(0);
		}
		return null;
	}

	@Override
	public List<Map<String, Object>> getEmpData(String sourceName, Map<String, Object> param) {
		String sql = "SELECT * FROM " + sourceName + " WHERE EMP_NO = ? ";
		List<Map<String, Object>> result = jdbcTemplate.queryForList(sql, param);
		if (result != null && result.size() != 0) {
			return result;
		}
		return null;
	}

	@Override
	public String hrEditorSourceInfoType(String sourceNo, final Long sessionNo) {

		Long sourceNoLong = Long.parseLong(sourceNo);

		return jdbcTemplate.execute(new org.springframework.jdbc.core.ConnectionCallback<String>() {
			@Override
			public String doInConnection(Connection con) throws SQLException {
				CallableStatement call = null;
				try {
					call = con.prepareCall("{ ? = call BMS.F_EDITOR_SQL_METADATA(?, ?) }");
					call.registerOutParameter(1, java.sql.Types.CLOB);
					call.setLong(2, sourceNoLong);
					call.setLong(3, sessionNo);
					call.execute();

					Clob clob = call.getClob(1);
					if (clob != null) {
						return clob.getSubString(1, (int) clob.length());
					} else {
						return null;
					}
				} finally {
					if (call != null) {
						call.close();
					}
				}
			}

		});
	}
}
