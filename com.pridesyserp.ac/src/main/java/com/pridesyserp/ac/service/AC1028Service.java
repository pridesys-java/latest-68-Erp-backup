/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.model.RepSetupDtl;
import com.pridesyserp.ac.model.RepSetup;
import java.util.List;
import java.util.Map;

public interface AC1028Service {
     RepSetup saveRepositorySetup(RepSetup repositorySetup);

    List<RepSetupDtl> saveRepositoryDtl(List<RepSetupDtl> RepositoryDtlList);

  
}
