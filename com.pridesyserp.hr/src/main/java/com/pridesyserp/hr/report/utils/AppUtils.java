package com.pridesyserp.hr.report.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.sql.Clob;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author juba
 */
public class AppUtils {

	private static final String DB_PARAM_STARTING_FORMAT = "P_";

	public static Long toLong(String val) {
		try {
			return Long.parseLong(val);
		} catch (Exception e) {
		}

		return 0L;
	}

	public static Long toLong(Object val) {
		try {
			return Long.parseLong(val.toString());
		} catch (Exception e) {
		}

		return 0L;
	}

	public static JSONArray toJsonArray(ResultSet resultSet) throws Exception {
		JSONArray jsonArray = new JSONArray();

		try {
			ResultSetMetaData metaData = resultSet.getMetaData();

			while (resultSet.next()) {
				JSONObject row = new JSONObject();
				int total_rows = metaData.getColumnCount();

				for (int i = 0; i < total_rows; i++) {
					Object value;
					if (metaData.getColumnTypeName(i + 1).equals("CLOB")) {
						Clob clob = resultSet.getClob(resultSet.getMetaData().getColumnLabel(i + 1));
						value = parseValue(parseClob(clob), metaData.getColumnTypeName(i + 1));
					} else {
						value = parseValue(resultSet.getObject(i + 1), metaData.getColumnTypeName(i + 1));
					}
					row.put(resultSet.getMetaData().getColumnLabel(i + 1).toUpperCase(), value);
				}

				jsonArray.put(row);
			}
		} catch (SQLException ex) {
			throw new Exception("SQL Exception ", ex);
		} catch (JSONException ex) {
			throw new Exception("Resultset to json creation problem  ", ex);
		}
		return jsonArray;
	}

	private static Object parseValue(Object value, String type) {
		Object result = value != null ? value : "";
		if (value == null) {
			result = JSONObject.NULL;
		}
		return result;
	}

	private static Object parseClob(Clob clob) throws Exception {
		String reportProperty = new String();
		try {
			if (clob != null) {
				reportProperty = clob.getSubString(1, (int) clob.length());
			}
		} catch (SQLException ex) {
			throw new Exception("SQL Exception ", ex);
		}
		return reportProperty;
	}

	public static JSONObject toJsonObject(ResultSet resultSet) throws Exception {
		JSONObject row = new JSONObject();
		try {
			ResultSetMetaData metaData = resultSet.getMetaData();
			if (resultSet.next()) {
				int total_rows = metaData.getColumnCount();
				for (int i = 0; i < total_rows; i++) {
					Object value;
					if (metaData.getColumnTypeName(i + 1).equals("CLOB")) {
						Clob clob = resultSet.getClob(resultSet.getMetaData().getColumnLabel(i + 1));
						value = parseValue(parseClob(clob), metaData.getColumnTypeName(i + 1));
					} else {
						value = parseValue(resultSet.getObject(i + 1), metaData.getColumnTypeName(i + 1));
					}
					row.put(resultSet.getMetaData().getColumnLabel(i + 1).toUpperCase(), value);
				}
			}
		} catch (SQLException ex) {
			throw new Exception("SQL Exception ", ex);
		} catch (JSONException ex) {
			throw new Exception("Resultset to json creation problem  ", ex);
		}
		return row;
	}

	public static long getCurrentTime() {
		return Calendar.getInstance().getTimeInMillis();
	}

	public static String getCurrentDateTime() {
		DateFormat dateFormat = new SimpleDateFormat("dd-MMMM-yy HH:mm:ss");
		Date date = new Date();
		System.out.println(dateFormat.format(date));
		return dateFormat.format(date);
	}

	public static JSONObject buildResponse(Object result) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", "01");
			jSONObject.put("RESULT", result);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static JSONObject buildResponse(JSONObject result) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", "01");
			jSONObject.put("RESULT", result);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static JSONObject buildResponse(JSONArray result) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", "01");
			jSONObject.put("RESULT", result);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static JSONObject buildResponse(String message) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", "01");
			jSONObject.put("MESSAGE", message);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static JSONObject buildError(String message) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", "00");
			jSONObject.put("MESSAGE", message);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static JSONObject buildError(String message, String status) {
		JSONObject jSONObject = new JSONObject();
		try {
			jSONObject = new JSONObject();
			jSONObject.put("STATUS", status);
			jSONObject.put("MESSAGE", message);
		} catch (JSONException ex) {

		}
		return jSONObject;
	}

	public static String getString(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return "";
		}
		try {
			return obj.get(key).toString();
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return "";
	}

	public static int toInt(String number) {
		try {
			return Integer.parseInt(number);
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0;
	}

	public static int toInt(Object number) {
		try {
			return Integer.parseInt(number.toString());
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0;
	}

	public static float toFloat(Object number) {
		try {
			return Float.parseFloat(number.toString());
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0.0f;
	}

	public static boolean toBoolean(Object val) {
		try {
			return (boolean) val;
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return false;
	}

	public static double toDouble(Object number) {
		try {
			return Double.parseDouble(number.toString());
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0.0f;
	}

	private static String buildDBParamFormat(String param) {
		StringBuilder dbParamFormat = new StringBuilder(":");

		if (!param.startsWith(DB_PARAM_STARTING_FORMAT)) {
			dbParamFormat.append(DB_PARAM_STARTING_FORMAT);
		}

		dbParamFormat.append(param);
		return dbParamFormat.toString();
	}

	public static long getLong(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return 0;
		}
		try {
			return toLong(obj.get(key));
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0;
	}

	public static int getInt(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return 0;
		}
		try {
			return toInt(obj.get(key));
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0;
	}

	public static boolean getBoolean(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return false;
		}
		try {
			return toBoolean(obj.get(key));
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return false;
	}

	public static double getDouble(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return 0.0;
		}
		try {
			return toDouble(obj.get(key));
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0.0;
	}

	public static float getFloat(Map<?, ?> obj, String key) {
		if (obj == null || key == null) {
			return 0.0f;
		}
		try {
			return toFloat(obj.get(key));
		} catch (Exception ex) {
			// ex.printStackTrace();
		}

		return 0.0f;
	}

	public static String getDateFromDateTimeStr(String oldstring) {
		try {
			Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(oldstring);
			String newstring = new SimpleDateFormat("dd-MM-yyyy").format(date);
			return newstring;
		} catch (Exception e) {
			return "";
		}

	}
}
