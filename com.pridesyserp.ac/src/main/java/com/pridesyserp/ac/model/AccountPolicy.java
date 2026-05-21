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
public class AccountPolicy extends Model {

    public String BU_ACC_NO;
    public Long USER_NO;
    public Long SECURITY_ACTIVE;
    public String EMP_NAME_ID;
    public String EMP_NAME;
    public Long BU_NO;
    public String BU_Name;
    public Long SQL_STATE;
    public List<AccountPolicyDtl> acctPolicyDtl;
    public static String  BU_ACC_NUMBER;
}
