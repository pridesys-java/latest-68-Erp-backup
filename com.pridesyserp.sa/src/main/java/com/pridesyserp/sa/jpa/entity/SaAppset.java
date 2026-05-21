
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "SA_APPSET")
public class SaAppset extends Model {

	@Id
	@Column(updatable = false)
	public Long APPSET_NO;

	@Column
	public Long SPECIFIC_JOBTITLE_NO;

	@Column
	public Long SPECIFIC_EMP_NO;

	@Column
	public Long LOCK_FLAG;

	@Column
	public Long BA_NO;

	@Column
	public Long BU_NO;

	@Column
	public String SUBMENU_ID;

	@Column
	public Long ORDER_SL;

	@Column
	public Long START_STATUS_NO;

	@Column
	public Long LAST_STATUS_NO;

	@Column
	public Long APP_PROCESSTYPE_NO;

	@Column
	public Long USER_PERMISSION_TYPE;

	@Column
	public String PAYMENT_MODE;

	@Column
	public Long MODULE_NO;

	@Column
	public Long ISSUE_TYPE;

	@Column
	public Double VAL_RANGE_FROM;

	@Column
	public Double VAL_RANGE_TO;

	@Column
	public Date EFFECT_DATE;

	@Column
	public String BILL_ON;

	@Transient
	public List<SaAppsetdtl> DTL_LIST;

}
