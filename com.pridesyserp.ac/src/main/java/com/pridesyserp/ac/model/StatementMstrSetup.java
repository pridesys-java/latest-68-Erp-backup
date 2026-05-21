/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author pridesys
 */
public class StatementMstrSetup extends Model {

    public String MSTR_SETUP_NO;
    public Long SL_NO;
    public String HEADING;
    public String ALIAS;
    public String FORMULA;
    public String SHOW_IN;
    public Long SQL_STATE;
    public List<StatementSetup> DTL_LIST;
    public static String  MSTR_NO;

}
