package com.pridesyserp.hc.dao.orcl;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Repository;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hc.dao.Hc1008Dao;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class Hc1008DaoOrcl implements Hc1008Dao {

	private final SpRepo spRepo;

	@Override
	public Map hc1008StickerDtlPreInsert(Map<String, Object> data) {
		Map<String, Object> param = new HashMap<>();
		param.put("P_STICKER_MST_NO", data.get("STICKER_MST_NO"));
		param.put("P_TOTAL_QTY", data.get("TOTAL_QTY"));

		Map result = spRepo.callProcedure("PG_HC1008_STICKER_DTL_PRE_INSERT", param);
		return result;

	}

}
