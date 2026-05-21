package com.pridesyserp.bi.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.sql.*;

public class ParserUtil {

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

					} else if (metaData.getColumnTypeName(i + 1).equals("BLOB")) {
						Blob blob = resultSet.getBlob(resultSet.getMetaData().getColumnLabel(i + 1));
						value = parseValue(parseBlob(blob), metaData.getColumnTypeName(i + 1));
					} else {
						value = parseValue(resultSet.getObject(i + 1), metaData.getColumnTypeName(i + 1));
					}
					row.put(resultSet.getMetaData().getColumnLabel(i + 1).toUpperCase(), value);
				}
			}
		} catch (SQLException ex) {
			throw new Exception(ex);
		} catch (JSONException ex) {
			throw new Exception(ex);
		}
		return row;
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
					} else if (metaData.getColumnTypeName(i + 1).equals("BLOB")) {
						Blob blob = resultSet.getBlob(resultSet.getMetaData().getColumnLabel(i + 1));
						value = parseValue(parseBlob(blob), metaData.getColumnTypeName(i + 1));
						blob.free();
					} else {
						value = parseValue(resultSet.getObject(i + 1), metaData.getColumnTypeName(i + 1));
					}
					row.put(resultSet.getMetaData().getColumnLabel(i + 1).toUpperCase(), value);
				}

				jsonArray.put(row);
			}
		} catch (SQLException ex) {
			throw new Exception(ex);
		} catch (JSONException ex) {
			throw new Exception(ex);
		}
		return jsonArray;
	}

	public static Object parseValue(Object value, String type) {
		Object result = value != null ? value : "";
		if (value == null) {
			result = JSONObject.NULL;
		}
		return result;
	}

	public static Object parseClob(Clob clob) throws Exception {
		if (clob == null)
			return "";
		String reportProperty = new String();
		try {
			if (clob != null) {
				reportProperty = clob.getSubString(1, (int) clob.length());
			}
		} catch (SQLException ex) {
			throw new Exception(ex);
		}
		return reportProperty;
	}

	public static String parseBlob(Blob blob) throws Exception {
		if (blob == null)
			return "";
		byte[] tiffBytes = blob.getBytes(1l, (int) blob.length());

		return "data:image/png;base64, " + tiffBytes;
	}

}
