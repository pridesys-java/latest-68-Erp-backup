/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.StatementMstrSetup;
import com.pridesyserp.ac.model.StatementSetup;
import java.sql.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1011Dao extends BaseDao {

   
    StatementMstrSetup saveStatement(StatementMstrSetup statementmstr);

    StatementSetup saveStatementSetupList(StatementSetup statementSetup);

}
