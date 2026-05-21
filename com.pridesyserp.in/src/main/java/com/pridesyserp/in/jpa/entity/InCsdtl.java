package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Clob;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_CSDTL")
public class InCsdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long CSDTL_NO;

	@Column
	public Long PACK_RATE;

	@Column
	public Long PACK_RATE_AMT;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Long VAT_AMT;

	@Column
	public Long TAX_AMT;

	@Column
	public Long DISCOUNT_AMT;

	@Column
	public String ATTR;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long UNIT_RATE;

	@Column
	public Long ACCEPT;

	@Column
	public Long VAT_PCT;

	@Column
	public Long TAX_PCT;

	@Column
	public Long CS_NO;

	@Column
	public Long PREQDTL_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long QTY;

	@Column
	public Long UOM_NO;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Long UNIT_CONVERTION;

	@Column
	public Date REQUIRED_DATE;

	@Column
	public String SPECIAL_NOTE;

	@Column
	public Long PREQ_NO;

	@Column
	public Long UNIT_RATE_1;

	@Column
	public Long UNIT_RATE_2;

	@Column
	public Long UNIT_RATE_3;

	@Column
	public Long UNIT_RATE_4;

	@Column
	public Long UNIT_RATE_5;

	@Column
	public Long ACCEPT_1;

	@Column
	public Long ACCEPT_2;

	@Column
	public Long ACCEPT_3;

	@Column
	public Long ACCEPT_4;

	@Column
	public Long ACCEPT_5;

	@Column
	public Long ACTIVE_STATUS;

	@Column
	public String AK_1;

	@Column
	public String AK_2;

	@Column
	public String AK_3;

	@Column
	public String AK_4;

	@Column
	public String AK_5;

	@Column
	public String AK_6;

	@Column
	public String AV_01_S1;

	@Column
	public String AV_02_S1;

	@Column
	public String AV_03_S1;

	@Column
	public String AV_04_S1;

	@Column
	public String AV_05_S1;

	@Column
	public String AV_06_S1;

	@Column
	public String AV_07_S1;

	@Column
	public String AV_08_S1;

	@Column
	public String AV_09_S1;

	@Column
	public String AV_10_S1;

	@Column
	public String AV_01_S2;

	@Column
	public String AV_02_S2;

	@Column
	public String AV_03_S2;

	@Column
	public String AV_04_S2;

	@Column
	public String AV_05_S2;

	@Column
	public String AV_06_S2;

	@Column
	public String AV_07_S2;

	@Column
	public String AV_08_S2;

	@Column
	public String AV_09_S2;

	@Column
	public String AV_10_S2;

	@Column
	public String AV_01_S3;

	@Column
	public String AV_02_S3;

	@Column
	public String AV_03_S3;

	@Column
	public String AV_04_S3;

	@Column
	public String AV_05_S3;

	@Column
	public String AV_06_S3;

	@Column
	public String AV_07_S3;

	@Column
	public String AV_08_S3;

	@Column
	public String AV_09_S3;

	@Column
	public String AV_10_S3;

	@Column
	public String AV_01_S4;

	@Column
	public String AV_02_S4;

	@Column
	public String AV_03_S4;

	@Column
	public String AV_04_S4;

	@Column
	public String AV_05_S4;

	@Column
	public String AV_06_S4;

	@Column
	public String AV_07_S4;

	@Column
	public String AV_08_S4;

	@Column
	public String AV_09_S4;

	@Column
	public String AV_10_S4;

	@Column
	public String AV_01_S5;

	@Column
	public String AV_02_S5;

	@Column
	public String AV_03_S5;

	@Column
	public String AV_04_S5;

	@Column
	public String AV_05_S5;

	@Column
	public String AV_06_S5;

	@Column
	public String AV_07_S5;

	@Column
	public String AV_08_S5;

	@Column
	public String AV_09_S5;

	@Column
	public String AV_10_S5;

	@Column
	public String AV_1_R;

	@Column
	public String AV_2_R;

	@Column
	public String AV_3_R;

	@Column
	public String AV_4_R;

	@Column
	public String AV_5_R;

	@Column
	public String AV_6_R;

	@Column
	public String AV_7_R;

	@Column
	public String AV_8_R;

	@Column
	public String AV_9_R;

	@Column
	public String AV_10_R;

	@Column
	public Long SUP_ITEM_NO_1;

	@Column
	public Long SUP_ITEM_NO_2;

	@Column
	public Long SUP_ITEM_NO_3;

	@Column
	public Long SUP_ITEM_NO_4;

	@Column
	public Long SUP_ITEM_NO_5;

	@Column
	public String REMARKS;

	@Column
	public Long GROUP_STOCK;

	@Column
	public Long STORE_STOCK;

	@Column
	public Long VAT_PCT_1;

	@Column
	public Long VAT_PCT_2;

	@Column
	public Long VAT_PCT_3;

	@Column
	public Long VAT_PCT_4;

	@Column
	public Long VAT_PCT_5;

	@Column
	public Long TAX_PCT_1;

	@Column
	public Long TAX_PCT_2;

	@Column
	public Long TAX_PCT_3;

	@Column
	public Long TAX_PCT_4;

	@Column
	public Long TAX_PCT_5;

	@Column
	public Long DISCOUNT_1;

	@Column
	public Long DISCOUNT_2;

	@Column
	public Long DISCOUNT_3;

	@Column
	public Long DISCOUNT_4;

	@Column
	public Long DISCOUNT_5;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public String COL1;

	@Column
	public String COL2;

	@Column
	public String COL3;

	@Column
	public String COL4;

	@Column
	public String COL5;

	@Column
	public String COL6;

	@Column
	public String COL7;

	@Column
	public String COL8;

	@Column
	public String COL9;

	@Column
	public String COL10;

	@Column
	public String ITEM_COLOR;

	@Column
	public String MODEL_INFO;

	@Column
	public Long BRAND_NO;

	@Column
	public Long ORIGIN_NO;

	@Column
	public Long CS_SUPPLIER_NO;

	@Column
	public Long TOLERANCE_PER;

	@Column
	public Long TAX_EXCLUDED_FLAG;

	@Column
	public Long VAT_EXCLUDED_FLAG;
	
	@Column
	public Long CSDTL_GROUP_NO;

}
