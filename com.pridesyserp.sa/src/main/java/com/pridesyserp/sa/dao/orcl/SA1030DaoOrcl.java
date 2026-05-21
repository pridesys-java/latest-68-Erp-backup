
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.sa.dao.SA1030Dao;
import com.pridesyserp.sa.jpa.entity.SaBu;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class SA1030DaoOrcl implements SA1030Dao {

	@Autowired
	SpRepo spRepo;

	@Override
	public void updateTree(SaBu master) {
		Map<String, Object> param = new HashMap<>();
		spRepo.callProcedure("pg_sa1030_update_tree", param);
	}

}
