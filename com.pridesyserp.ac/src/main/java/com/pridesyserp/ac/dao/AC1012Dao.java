package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Nature;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public interface AC1012Dao extends BaseDao {

  

    Nature saveNature(Nature nature);

    public Integer naturesDelete(String natureId);

    Integer saveNatures(Map<String, Object> params, Long userNo, Long companyNo);

}
