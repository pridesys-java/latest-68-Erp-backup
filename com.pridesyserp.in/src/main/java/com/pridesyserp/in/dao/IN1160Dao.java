/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1160Dao {

    Map procPostInsertWoDtl(InWorkorderdtl master);

    Map procPostUpdateWoDtl(InWorkorderdtl master);

}
