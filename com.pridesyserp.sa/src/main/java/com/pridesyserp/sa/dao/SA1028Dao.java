/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.sa.dao;
import com.pridesyserp.sa.jpa.entity.SaUser;
import java.util.Map;

public interface SA1028Dao extends BaseDao {
    public boolean saveUpdate(Map<String,Object> data);
}
