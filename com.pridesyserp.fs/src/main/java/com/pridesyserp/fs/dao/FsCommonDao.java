
package com.pridesyserp.fs.dao;

import java.util.Map;

import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan on 16th March 2026
 */

@Repository
public interface FsCommonDao extends BaseDao {

	Map itemStockQty(Map<String, Object> data);

}
