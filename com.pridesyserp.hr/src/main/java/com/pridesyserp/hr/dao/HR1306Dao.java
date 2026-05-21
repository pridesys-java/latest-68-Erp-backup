
package com.pridesyserp.hr.dao;

import java.sql.Date;

import com.pridesyserp.hr.jpa.entity.HrTransferReq;

public interface HR1306Dao extends BaseDao {
	String getTransferReqId(HrTransferReq master);

	Long getOldBasic(Long eMP_NO, Date tRANSFER_DATE);

	Long getOldGross(Long eMP_NO, Date tRANSFER_DATE);
}
