package com.pridesyserp.bi.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Clob;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "BI_USER_GRANTOBJ")
public class BiUserGrantobj extends Model {

	@Id
	@Column(updatable = false)
	public Long USER_GRANTOBJ_NO;

	@Column
	public String USER_GRANTOBJ_ID;

	@Column
	public Long USER_NO;

	@Column
	public String VIEW_NAME;

	@Column
	public Clob SQL_TXT;

	@Column
	public String SOURCE_TYPE;

	@Column
	public String SHARE_TYPE;

	@Column
	public String SELECTED_USERS;

}
