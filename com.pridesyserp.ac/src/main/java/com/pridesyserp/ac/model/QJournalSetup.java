/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.util.List;

/**
 *
 * @author LENOVO
 */
public class QJournalSetup extends Model {

    public String QJ_NO;
    public String QJ_NAME;
    public String DESCR;
    public Long VTYPE_NO;
    public String V_ID;
    public String V_DATE;
    public Long BA_NO;
    public String BA_NAME;

    public static String QJ_NUMBER;
    public List<QJournalDtls> qJournalDtls;

}
