package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERDTL")
public class GrOrderdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERDTL_NO;

	@Column
	public Long ORDER_NO;

	@Column
	public String PO_NO;

	@Column
	public Long PO_QTY;

	@Column
	public Long QTY_UNIT;

	@Column
	public Double PO_RATE;

	@Column
	public Long PO_VALUE;

	@Column
	public Date DEL_DATE;

	@Column
	public Long DELMODE_NO;

	@Column
	public String SIZE_GRP;

	@Column
	public Long NO_OF_COLOR;

	@Column
	public String S_1;

	@Column
	public String S_2;

	@Column
	public String S_3;

	@Column
	public String S_4;

	@Column
	public String S_5;

	@Column
	public String S_6;

	@Column
	public String S_7;

	@Column
	public String S_8;

	@Column
	public String S_9;

	@Column
	public String S_10;

	@Column
	public String S_11;

	@Column
	public String S_12;

	@Column
	public String S_13;

	@Column
	public String S_14;

	@Column
	public String S_15;

	@Column
	public String S_16;

	@Column
	public String S_17;

	@Column
	public String S_18;

	@Column
	public String S_19;

	@Column
	public String S_20;

	@Column
	public Long PORT_NO;

	@Column
	public String DEST_COUNTRY_NO;

	@Column
	public Long LOT;

	@Column
	public String ASSORT_STATUS;

	@Column
	public Date PCD;

	@Column
	public String S_21;

	@Column
	public String S_22;

	@Column
	public String S_23;

	@Column
	public String S_24;

	@Column
	public String S_25;

	@Column
	public String S_26;

	@Column
	public String S_27;

	@Column
	public String S_28;

	@Column
	public String S_29;

	@Column
	public String S_30;

	@Column
	public String S_31;

	@Column
	public String S_32;

	@Column
	public String R_1;

	@Column
	public String R_2;

	@Column
	public String R_3;

	@Column
	public String R_4;

	@Column
	public String R_5;

	@Column
	public String R_6;

	@Column
	public String R_7;

	@Column
	public String R_8;

	@Column
	public String R_9;

	@Column
	public String R_10;

	@Column
	public String R_11;

	@Column
	public String R_12;

	@Column
	public String R_13;

	@Column
	public String R_14;

	@Column
	public String R_15;

	@Column
	public String R_16;

	@Column
	public String R_17;

	@Column
	public String R_18;

	@Column
	public String R_19;

	@Column
	public String R_20;

	@Column
	public String R_21;

	@Column
	public String R_22;

	@Column
	public String R_23;

	@Column
	public String R_24;

	@Column
	public String R_25;

	@Column
	public String R_26;

	@Column
	public String R_27;

	@Column
	public String R_28;

	@Column
	public String R_29;

	@Column
	public String R_30;

	@Column
	public String R_31;

	@Column
	public String R_32;

	@Column
	public String PO_DESC;

	@Column
	public String S_33;

	@Column
	public String S_34;

	@Column
	public String S_35;

	@Column
	public String S_36;

	@Column
	public String S_37;

	@Column
	public String S_38;

	@Column
	public String S_39;

	@Column
	public String S_40;

	@Column
	public String S_41;

	@Column
	public String S_42;

	@Column
	public String S_43;

	@Column
	public String S_44;

	@Column
	public String S_45;

	@Column
	public String S_46;

	@Column
	public String S_47;

	@Column
	public String S_48;

	@Column
	public String S_49;

	@Column
	public String S_50;

	@Column
	public String R_33;

	@Column
	public String R_34;

	@Column
	public String R_35;

	@Column
	public String R_36;

	@Column
	public String R_37;

	@Column
	public String R_38;

	@Column
	public String R_39;

	@Column
	public String R_40;

	@Column
	public String R_41;

	@Column
	public String R_42;

	@Column
	public String R_43;

	@Column
	public String R_44;

	@Column
	public String R_45;

	@Column
	public String R_46;

	@Column
	public String R_47;

	@Column
	public String R_48;

	@Column
	public String R_49;

	@Column
	public String R_50;

	@Column
	public Long S_1_NO;

	@Column
	public Long S_2_NO;

	@Column
	public Long S_3_NO;

	@Column
	public Long S_4_NO;

	@Column
	public Long S_5_NO;

	@Column
	public Long S_6_NO;

	@Column
	public Long S_7_NO;

	@Column
	public Long S_8_NO;

	@Column
	public Long S_9_NO;

	@Column
	public Long S_10_NO;

	@Column
	public Long S_11_NO;

	@Column
	public Long S_12_NO;

	@Column
	public Long S_13_NO;

	@Column
	public Long S_14_NO;

	@Column
	public Long S_15_NO;

	@Column
	public Long S_16_NO;

	@Column
	public Long S_17_NO;

	@Column
	public Long S_18_NO;

	@Column
	public Long S_19_NO;

	@Column
	public Long S_20_NO;

	@Column
	public Long S_21_NO;

	@Column
	public Long S_22_NO;

	@Column
	public Long S_23_NO;

	@Column
	public Long S_24_NO;

	@Column
	public Long S_25_NO;

	@Column
	public Long S_26_NO;

	@Column
	public Long S_27_NO;

	@Column
	public Long S_28_NO;

	@Column
	public Long S_29_NO;

	@Column
	public Long S_30_NO;

	@Column
	public Long S_31_NO;

	@Column
	public Long S_32_NO;

	@Column
	public Long S_33_NO;

	@Column
	public Long S_34_NO;

	@Column
	public Long S_35_NO;

	@Column
	public Long S_36_NO;

	@Column
	public Long S_37_NO;

	@Column
	public Long S_38_NO;

	@Column
	public Long S_39_NO;

	@Column
	public Long S_40_NO;

	@Column
	public Long S_41_NO;

	@Column
	public Long S_42_NO;

	@Column
	public Long S_43_NO;

	@Column
	public Long S_44_NO;

	@Column
	public Long S_45_NO;

	@Column
	public Long S_46_NO;

	@Column
	public Long S_47_NO;

	@Column
	public Long S_48_NO;

	@Column
	public Long S_49_NO;

	@Column
	public Long S_50_NO;

	@Column
	public String BUYER_LOT;

	@Column
	public Long PROJECTIONDTL_NO;

	@Column
	public String NOTE;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long REF_ORDERDTL_NO;

	@Column
	public Long PLAN_COMPANY_NO;

	@Column
	public Long MFG_SUPPLIER_NO;

	@Column
	public Date PO_RECEIVED_DATE;

	@Column
	public Long PO_STATUS;

	@Column
	public Date CENTER_PLAN_DATE;

	@Column
	public Long FAB_OPT;

	@Column
	public String R_51;

	@Column
	public String R_52;

	@Column
	public String R_53;

	@Column
	public String R_54;

	@Column
	public String R_55;

	@Column
	public String R_56;

	@Column
	public String R_57;

	@Column
	public String R_58;

	@Column
	public String R_59;

	@Column
	public String R_60;

	@Column
	public String R_61;

	@Column
	public String R_62;

	@Column
	public String R_63;

	@Column
	public String R_64;

	@Column
	public String R_65;

	@Column
	public String R_66;

	@Column
	public String R_67;

	@Column
	public String R_68;

	@Column
	public String R_69;

	@Column
	public String R_70;

	@Column
	public String R_71;

	@Column
	public String R_72;

	@Column
	public String R_73;

	@Column
	public String R_74;

	@Column
	public String R_75;

	@Column
	public String R_76;

	@Column
	public String R_77;

	@Column
	public String R_78;

	@Column
	public String R_79;

	@Column
	public String R_80;

	@Column
	public String R_81;

	@Column
	public String R_82;

	@Column
	public String R_83;

	@Column
	public String R_84;

	@Column
	public String R_85;

	@Column
	public String R_86;

	@Column
	public String R_87;

	@Column
	public String R_88;

	@Column
	public String R_89;

	@Column
	public String R_90;

	@Column
	public String R_91;

	@Column
	public String R_92;

	@Column
	public String R_93;

	@Column
	public String R_94;

	@Column
	public String R_95;

	@Column
	public String R_96;

	@Column
	public String R_97;

	@Column
	public String R_98;

	@Column
	public String R_99;

	@Column
	public String R_100;

	@Column
	public Long S_51_NO;

	@Column
	public Long S_52_NO;

	@Column
	public Long S_53_NO;

	@Column
	public Long S_54_NO;

	@Column
	public Long S_55_NO;

	@Column
	public Long S_56_NO;

	@Column
	public Long S_57_NO;

	@Column
	public Long S_58_NO;

	@Column
	public Long S_59_NO;

	@Column
	public Long S_60_NO;

	@Column
	public Long S_61_NO;

	@Column
	public Long S_62_NO;

	@Column
	public Long S_63_NO;

	@Column
	public Long S_64_NO;

	@Column
	public Long S_65_NO;

	@Column
	public Long S_66_NO;

	@Column
	public Long S_67_NO;

	@Column
	public Long S_68_NO;

	@Column
	public Long S_69_NO;

	@Column
	public Long S_70_NO;

	@Column
	public Long S_71_NO;

	@Column
	public Long S_72_NO;

	@Column
	public Long S_73_NO;

	@Column
	public Long S_74_NO;

	@Column
	public Long S_75_NO;

	@Column
	public Long S_76_NO;

	@Column
	public Long S_77_NO;

	@Column
	public Long S_78_NO;

	@Column
	public Long S_79_NO;

	@Column
	public Long S_80_NO;

	@Column
	public Long S_81_NO;

	@Column
	public Long S_82_NO;

	@Column
	public Long S_83_NO;

	@Column
	public Long S_84_NO;

	@Column
	public Long S_85_NO;

	@Column
	public Long S_86_NO;

	@Column
	public Long S_87_NO;

	@Column
	public Long S_88_NO;

	@Column
	public Long S_89_NO;

	@Column
	public Long S_90_NO;

	@Column
	public Long S_91_NO;

	@Column
	public Long S_92_NO;

	@Column
	public Long S_93_NO;

	@Column
	public Long S_94_NO;

	@Column
	public Long S_95_NO;

	@Column
	public Long S_96_NO;

	@Column
	public Long S_97_NO;

	@Column
	public Long S_98_NO;

	@Column
	public Long S_99_NO;

	@Column
	public Long S_100_NO;

	@Column
	public String S_51;

	@Column
	public String S_52;

	@Column
	public String S_53;

	@Column
	public String S_54;

	@Column
	public String S_55;

	@Column
	public String S_56;

	@Column
	public String S_57;

	@Column
	public String S_58;

	@Column
	public String S_59;

	@Column
	public String S_60;

	@Column
	public String S_61;

	@Column
	public String S_62;

	@Column
	public String S_63;

	@Column
	public String S_64;

	@Column
	public String S_65;

	@Column
	public String S_66;

	@Column
	public String S_67;

	@Column
	public String S_68;

	@Column
	public String S_69;

	@Column
	public String S_70;

	@Column
	public String S_71;

	@Column
	public String S_72;

	@Column
	public String S_73;

	@Column
	public String S_74;

	@Column
	public String S_75;

	@Column
	public String S_76;

	@Column
	public String S_77;

	@Column
	public String S_78;

	@Column
	public String S_79;

	@Column
	public String S_80;

	@Column
	public String S_81;

	@Column
	public String S_82;

	@Column
	public String S_83;

	@Column
	public String S_84;

	@Column
	public String S_85;

	@Column
	public String S_86;

	@Column
	public String S_87;

	@Column
	public String S_88;

	@Column
	public String S_89;

	@Column
	public String S_90;

	@Column
	public String S_91;

	@Column
	public String S_92;

	@Column
	public String S_93;

	@Column
	public String S_94;

	@Column
	public String S_95;

	@Column
	public String S_96;

	@Column
	public String S_97;

	@Column
	public String S_98;

	@Column
	public String S_99;

	@Column
	public String S_100;

	@Column
	public String S_101;

	@Column
	public String S_102;

	@Column
	public String S_103;

	@Column
	public String S_104;

	@Column
	public String S_105;

	@Column
	public String S_106;

	@Column
	public String S_107;

	@Column
	public String S_108;

	@Column
	public String S_109;

	@Column
	public String S_110;

	@Column
	public String S_111;

	@Column
	public String S_112;

	@Column
	public String S_113;

	@Column
	public String S_114;

	@Column
	public String S_115;

	@Column
	public String S_116;

	@Column
	public String S_117;

	@Column
	public String S_118;

	@Column
	public String S_119;

	@Column
	public String S_120;

	@Column
	public String S_121;

	@Column
	public String S_122;

	@Column
	public String S_123;

	@Column
	public String S_124;

	@Column
	public String S_125;

	@Column
	public String S_126;

	@Column
	public String S_127;

	@Column
	public String S_128;

	@Column
	public String S_129;

	@Column
	public String S_130;

	@Column
	public String S_131;

	@Column
	public String S_132;

	@Column
	public String S_133;

	@Column
	public String S_134;

	@Column
	public String S_135;

	@Column
	public String S_136;

	@Column
	public String S_137;

	@Column
	public String S_138;

	@Column
	public String S_139;

	@Column
	public String S_140;

	@Column
	public String S_141;

	@Column
	public String S_142;

	@Column
	public String S_143;

	@Column
	public String S_144;

	@Column
	public String S_145;

	@Column
	public String S_146;

	@Column
	public String S_147;

	@Column
	public String S_148;

	@Column
	public String S_149;

	@Column
	public String S_150;

	@Column
	public String S_151;

	@Column
	public String S_152;

	@Column
	public String S_153;

	@Column
	public String S_154;

	@Column
	public String S_155;

	@Column
	public String S_156;

	@Column
	public String S_157;

	@Column
	public String S_158;

	@Column
	public String S_159;

	@Column
	public String S_160;

	@Column
	public String S_161;

	@Column
	public String S_162;

	@Column
	public String S_163;

	@Column
	public String S_164;

	@Column
	public String S_165;

	@Column
	public String S_166;

	@Column
	public String S_167;

	@Column
	public String S_168;

	@Column
	public String S_169;

	@Column
	public String S_170;

	@Column
	public String S_171;

	@Column
	public String S_172;

	@Column
	public String S_173;

	@Column
	public String S_174;

	@Column
	public String S_175;

	@Column
	public String S_176;

	@Column
	public String S_177;

	@Column
	public String S_178;

	@Column
	public String S_179;

	@Column
	public String S_180;

	@Column
	public String S_181;

	@Column
	public String S_182;

	@Column
	public String S_183;

	@Column
	public String S_184;

	@Column
	public String S_185;

	@Column
	public String S_186;

	@Column
	public String S_187;

	@Column
	public String S_188;

	@Column
	public String S_189;

	@Column
	public String S_190;

	@Column
	public String S_191;

	@Column
	public String S_192;

	@Column
	public String S_193;

	@Column
	public String S_194;

	@Column
	public String S_195;

	@Column
	public String S_196;

	@Column
	public String S_197;

	@Column
	public String S_198;

	@Column
	public String S_199;

	@Column
	public String S_200;

	@Column
	public Long S_101_NO;

	@Column
	public Long S_102_NO;

	@Column
	public Long S_103_NO;

	@Column
	public Long S_104_NO;

	@Column
	public Long S_105_NO;

	@Column
	public Long S_106_NO;

	@Column
	public Long S_107_NO;

	@Column
	public Long S_108_NO;

	@Column
	public Long S_109_NO;

	@Column
	public Long S_110_NO;

	@Column
	public Long S_111_NO;

	@Column
	public Long S_112_NO;

	@Column
	public Long S_113_NO;

	@Column
	public Long S_114_NO;

	@Column
	public Long S_115_NO;

	@Column
	public Long S_116_NO;

	@Column
	public Long S_117_NO;

	@Column
	public Long S_118_NO;

	@Column
	public Long S_119_NO;

	@Column
	public Long S_120_NO;

	@Column
	public Long S_121_NO;

	@Column
	public Long S_122_NO;

	@Column
	public Long S_123_NO;

	@Column
	public Long S_124_NO;

	@Column
	public Long S_125_NO;

	@Column
	public Long S_126_NO;

	@Column
	public Long S_127_NO;

	@Column
	public Long S_128_NO;

	@Column
	public Long S_129_NO;

	@Column
	public Long S_130_NO;

	@Column
	public Long S_131_NO;

	@Column
	public Long S_132_NO;

	@Column
	public Long S_133_NO;

	@Column
	public Long S_134_NO;

	@Column
	public Long S_135_NO;

	@Column
	public Long S_136_NO;

	@Column
	public Long S_137_NO;

	@Column
	public Long S_138_NO;

	@Column
	public Long S_139_NO;

	@Column
	public Long S_140_NO;

	@Column
	public Long S_141_NO;

	@Column
	public Long S_142_NO;

	@Column
	public Long S_143_NO;

	@Column
	public Long S_144_NO;

	@Column
	public Long S_145_NO;

	@Column
	public Long S_146_NO;

	@Column
	public Long S_147_NO;

	@Column
	public Long S_148_NO;

	@Column
	public Long S_149_NO;

	@Column
	public Long S_150_NO;

	@Column
	public Long S_151_NO;

	@Column
	public Long S_152_NO;

	@Column
	public Long S_153_NO;

	@Column
	public Long S_154_NO;

	@Column
	public Long S_155_NO;

	@Column
	public Long S_156_NO;

	@Column
	public Long S_157_NO;

	@Column
	public Long S_158_NO;

	@Column
	public Long S_159_NO;

	@Column
	public Long S_160_NO;

	@Column
	public Long S_161_NO;

	@Column
	public Long S_162_NO;

	@Column
	public Long S_163_NO;

	@Column
	public Long S_164_NO;

	@Column
	public Long S_165_NO;

	@Column
	public Long S_166_NO;

	@Column
	public Long S_167_NO;

	@Column
	public Long S_168_NO;

	@Column
	public Long S_169_NO;

	@Column
	public Long S_170_NO;

	@Column
	public Long S_171_NO;

	@Column
	public Long S_172_NO;

	@Column
	public Long S_173_NO;

	@Column
	public Long S_174_NO;

	@Column
	public Long S_175_NO;

	@Column
	public Long S_176_NO;

	@Column
	public Long S_177_NO;

	@Column
	public Long S_178_NO;

	@Column
	public Long S_179_NO;

	@Column
	public Long S_180_NO;

	@Column
	public Long S_181_NO;

	@Column
	public Long S_182_NO;

	@Column
	public Long S_183_NO;

	@Column
	public Long S_184_NO;

	@Column
	public Long S_185_NO;

	@Column
	public Long S_186_NO;

	@Column
	public Long S_187_NO;

	@Column
	public Long S_188_NO;

	@Column
	public Long S_189_NO;

	@Column
	public Long S_190_NO;

	@Column
	public Long S_191_NO;

	@Column
	public Long S_192_NO;

	@Column
	public Long S_193_NO;

	@Column
	public Long S_194_NO;

	@Column
	public Long S_195_NO;

	@Column
	public Long S_196_NO;

	@Column
	public Long S_197_NO;

	@Column
	public Long S_198_NO;

	@Column
	public Long S_199_NO;

	@Column
	public Long S_200_NO;

	@Column
	public String R_101;

	@Column
	public String R_102;

	@Column
	public String R_103;

	@Column
	public String R_104;

	@Column
	public String R_105;

	@Column
	public String R_106;

	@Column
	public String R_107;

	@Column
	public String R_108;

	@Column
	public String R_109;

	@Column
	public String R_110;

	@Column
	public String R_111;

	@Column
	public String R_112;

	@Column
	public String R_113;

	@Column
	public String R_114;

	@Column
	public String R_115;

	@Column
	public String R_116;

	@Column
	public String R_117;

	@Column
	public String R_118;

	@Column
	public String R_119;

	@Column
	public String R_120;

	@Column
	public String R_121;

	@Column
	public String R_122;

	@Column
	public String R_123;

	@Column
	public String R_124;

	@Column
	public String R_125;

	@Column
	public String R_126;

	@Column
	public String R_127;

	@Column
	public String R_128;

	@Column
	public String R_129;

	@Column
	public String R_130;

	@Column
	public String R_131;

	@Column
	public String R_132;

	@Column
	public String R_133;

	@Column
	public String R_134;

	@Column
	public String R_135;

	@Column
	public String R_136;

	@Column
	public String R_137;

	@Column
	public String R_138;

	@Column
	public String R_139;

	@Column
	public String R_140;

	@Column
	public String R_141;

	@Column
	public String R_142;

	@Column
	public String R_143;

	@Column
	public String R_144;

	@Column
	public String R_145;

	@Column
	public String R_146;

	@Column
	public String R_147;

	@Column
	public String R_148;

	@Column
	public String R_149;

	@Column
	public String R_150;

	@Column
	public String R_151;

	@Column
	public String R_152;

	@Column
	public String R_153;

	@Column
	public String R_154;

	@Column
	public String R_155;

	@Column
	public String R_156;

	@Column
	public String R_157;

	@Column
	public String R_158;

	@Column
	public String R_159;

	@Column
	public String R_160;

	@Column
	public String R_161;

	@Column
	public String R_162;

	@Column
	public String R_163;

	@Column
	public String R_164;

	@Column
	public String R_165;

	@Column
	public String R_166;

	@Column
	public String R_167;

	@Column
	public String R_168;

	@Column
	public String R_169;

	@Column
	public String R_170;

	@Column
	public String R_171;

	@Column
	public String R_172;

	@Column
	public String R_173;

	@Column
	public String R_174;

	@Column
	public String R_175;

	@Column
	public String R_176;

	@Column
	public String R_177;

	@Column
	public String R_178;

	@Column
	public String R_179;

	@Column
	public String R_180;

	@Column
	public String R_181;

	@Column
	public String R_182;

	@Column
	public String R_183;

	@Column
	public String R_184;

	@Column
	public String R_185;

	@Column
	public String R_186;

	@Column
	public String R_187;

	@Column
	public String R_188;

	@Column
	public String R_189;

	@Column
	public String R_190;

	@Column
	public String R_191;

	@Column
	public String R_192;

	@Column
	public String R_193;

	@Column
	public String R_194;

	@Column
	public String R_195;

	@Column
	public String R_196;

	@Column
	public String R_197;

	@Column
	public String R_198;

	@Column
	public String R_199;

	@Column
	public String R_200;

	@Column
	public Long CLOSE_BY;

	@Column
	public Date CLOSE_DATE;

	@Transient
	public List<GrOrdersizedtl> DTL_LIST;

}
