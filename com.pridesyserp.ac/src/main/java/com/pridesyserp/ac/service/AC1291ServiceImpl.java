package com.pridesyserp.ac.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.ac.dao.AC1291Dao;

/**
 * @author Md. Meher dewan
 */

@Service
public class AC1291ServiceImpl implements AC1291Service {
	
    @Autowired
    private AC1291Dao dao;

	@Override
	public Map saveApproval(Map<String, Object> requestDto) {
		Map result = dao.saveApproval(requestDto);
		return result;
	}

}
