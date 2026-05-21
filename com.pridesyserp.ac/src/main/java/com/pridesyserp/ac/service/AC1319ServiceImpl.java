package com.pridesyserp.ac.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.ac.dao.AC1319Dao;

/**
 * @author Md. Meher dewan
 */

@Service
public class AC1319ServiceImpl implements AC1319Service {
	
    @Autowired
    private AC1319Dao dao;

	@Override
	public Map callPostEftVoucher(Map<String, Object> requestDto) {
		Map result = dao.callPostEftVoucher(requestDto);
		return result;
	}

	
}
