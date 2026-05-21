/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public interface HR1126Dao extends BaseDao {
    public List<Map<String,Object>> getSourcInfoPrivilege(HashMap<String,Object> params);
}
