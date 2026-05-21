/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.RepSetupDtl;
import com.pridesyserp.ac.model.RepSetup;
import java.util.List;
import java.util.Map;

/**
 *
 * @author pridesys
 */
public interface AC1029Dao extends BaseDao {

    //Period savePeriod(Period period);
    // List getHeading();
    

    RepSetup saveRepositorySetup(RepSetup repositorySetup);

    RepSetupDtl saveRepositoryDtl(RepSetupDtl repositoryDtl);
     String RepositoryDelete(String rpNo);
    
  
}
