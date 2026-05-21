/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.RepSetup;
import com.pridesyserp.ac.model.RepSetupDtl;


/**
 *
 * @author pridesys
 */
public interface AC1028Dao extends BaseDao {

    

    RepSetup saveRepositorySetup(RepSetup repositorySetup);

    RepSetupDtl saveRepositoryDtl(RepSetupDtl repositoryDtl);
     String RepositoryDelete(String rpNo);
    
 
}
