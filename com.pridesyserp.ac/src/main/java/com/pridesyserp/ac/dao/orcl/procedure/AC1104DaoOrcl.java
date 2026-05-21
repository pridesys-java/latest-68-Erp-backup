/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1104Dao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
import java.sql.Types;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1104DaoOrcl implements AC1104Dao {

    private NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    AC1104DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;
    }

   

    }


