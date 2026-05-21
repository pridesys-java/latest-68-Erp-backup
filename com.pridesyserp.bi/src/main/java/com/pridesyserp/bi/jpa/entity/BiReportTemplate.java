package com.pridesyserp.bi.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Clob;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "BI_REPORT_TEMPLATE")
public class BiReportTemplate extends Model {

	@Id
	@Column(updatable = false)
	public Long REPORT_TEMPLATE_NO;

	@Column
	public Long USER_NO;

	@Column
	public String TEMPLATE_NAME;

	@Column
	public Clob TEMPLATE_SQL;

	@Column
	public Long SHARE_FLAG;

	@Column
	public Long SHARE_TYPE;

	@Column
	public String SHARE_TO_USER;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Clob REPORT_PROPERTY;

	@Column
	public String SOURCE_NAME;

	@Column
	public Long USER_GRANTOBJ_NO;

}
