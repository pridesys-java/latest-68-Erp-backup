/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1001Dao extends BaseDao {

    Map createStoreItem(InItem data);

    Map createAssignAll(InItem data);

    Map createAssignGroupModule(InItem data);

    Map procBuAccApply(InItem data);

    Map procOrderTypeAccApply(InItem data);

    Map procAssignGroup(InStoreitem data);

    Map procAddAll(InItem data);

    Map procStoreAccApply(InItem data);

    String getItemId(InItem subItemOf);

}
