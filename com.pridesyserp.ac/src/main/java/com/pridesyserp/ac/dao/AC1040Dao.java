/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.ac.model.RefCompany;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public interface AC1040Dao extends BaseDao {

    //Period savePeriod(Period period);
   

    Reference saveReference(Reference reference);

    RefCompany saveRefCompany(RefCompany refCompany);

    String referenceDelete(String refNo);

}
