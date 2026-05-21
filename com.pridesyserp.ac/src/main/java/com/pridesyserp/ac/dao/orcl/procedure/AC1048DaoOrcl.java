/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1048Dao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public class AC1048DaoOrcl implements AC1048Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1048DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

   

}
