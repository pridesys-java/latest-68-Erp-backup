package com.pridesyserp.in.dao;

import java.util.Map;

import com.pridesyserp.in.dto.IN1283SplitDto;

public interface IN1283Dao extends BaseDao{

	Map saveSplit(Map<String, Object> data);
}
