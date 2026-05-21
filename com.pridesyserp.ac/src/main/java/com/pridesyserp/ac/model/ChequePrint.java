/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class ChequePrint extends Model {

    public String CHEQUE_NO;
    public String PAY_TO;
    public Double AMOUNT;
    public Date CHEQUE_DATE;

    public Long SQL_STATE;
}
