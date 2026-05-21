/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.RepSetup;
import com.pridesyserp.ac.model.RepSetupDtl;

import java.util.List;

//import java.util.Map;
/**
 *
 * @author pridesys
 */
public interface AC1009Service {

    RepSetup saveRepositorySetup(RepSetup repositorySetup);

    List<RepSetupDtl> saveRepositoryDtl(List<RepSetupDtl> RepositoryDtlList);

}
