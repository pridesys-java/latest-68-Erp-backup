/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sa.dao;

import com.pridesyserp.sa.dao.BaseDao;
import com.pridesyserp.sa.dto.Sa1008Dto;
import java.util.Map;

/**
 *
 * @author ASIF AHMED (31-Jan-2022)
 */
public interface SA1008Dao extends BaseDao {

     public Map userPrivilege(Sa1008Dto data);

    public Map grantPrivilege(Sa1008Dto data);

    public Map changePassword(Sa1008Dto data);

}
