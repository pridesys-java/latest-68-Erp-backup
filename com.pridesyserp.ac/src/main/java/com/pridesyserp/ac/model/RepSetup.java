/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.util.List;

/**
 *
 * @author pridesys
 */
public class RepSetup extends Model {

    public String RP_NO;
    public String REP_TYPE;
    public String RP_NAME;
    public String DESCR;
    public static String RP_NUMBER;
    public Long SQL_STATE;
    public List<RepSetupDtl> RepositoryDtlList;
    public List<RepSetupDtl> CostRepositoryDtlList;
    public List<RepSetupDtl> BaRepositoryDtlList;

}
