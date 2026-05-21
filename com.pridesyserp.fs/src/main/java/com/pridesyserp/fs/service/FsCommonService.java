
package com.pridesyserp.fs.service;

import com.pridesyserp.fs.dao.FsCommonDao;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * @author Md. Meher Dewan on 16th March 2026
 */

@Service
@RequiredArgsConstructor
public class FsCommonService {
	private final FsCommonDao dao;

	@Transactional
	public List<Map<String, Object>> itemStockQty(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = new ArrayList<>();
		for (Map data : request) {
			data = dao.itemStockQty(data);
			response.add(data);
		}
		return response;
	}

}
