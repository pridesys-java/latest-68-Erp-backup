package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_HM_CONFIG")
public class GrHmConfig extends Model {

	@Id
	@Column(updatable = false)
	public Long GR_HM_CONFIG_NO;

	@Column
	public String CLIENT_ID;

	@Column
	public String CLIENT_SECRET;

	@Column
	public String GRANT_TYPE;

	@Column
	public String SCOPE;

	@Column
	public String LOGIN_TOKEN_URL;

	@Column
	public String ORDER_API_URL;
	
	@Column
	public String HM_GET_ORDER_LIST_URL;
	
	@Column
	public String OCP_APIM_SUBSCRIPTION_KEY;

}
