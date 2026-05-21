package com.pridesyserp.ac.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.ac.dao.AC1300Dao;

/**
 * @author Md. Meher dewan
 */

@Service
public class AC1300ServiceImpl implements AC1300Service {
	
    @Autowired
    private AC1300Dao dao;

	@Override
	public Map saveApproval(Map<String, Object> requestDto) {
		Map result = dao.saveApproval(requestDto);
		return result;
	}

}
