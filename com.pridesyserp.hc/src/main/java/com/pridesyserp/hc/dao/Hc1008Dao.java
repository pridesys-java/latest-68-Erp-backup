/*
 * To change this license header, choose License Headers in.pr.ject.pr.perties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hc.dao;

import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 2nd April 2026
 */

@Repository
public interface Hc1008Dao extends BaseDao {

	Map hc1008StickerDtlPreInsert(Map<String, Object> data);

}
