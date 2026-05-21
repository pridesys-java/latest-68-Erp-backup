package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="GR_ORDERCOUNTRYDTL") 
public class GrOrdercountrydtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERCOUNTRYDTL_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public String ASSORT_STATUS;

	@Column
	public Long DEST_COUNTRY_NO;

	@Column
	public String COUNTRY_CODE;

	@Column
	public Date DEL_DATE;

	@Column
	public Date EXFACTORY_DATE;

	@Column
	public Long CUT_OFF_NO;

	@Column
	public String SHADE;

	@Column
	public Long SIZE_QTY_1;

	@Column
	public Long SIZE_QTY_2;

	@Column
	public Long SIZE_QTY_3;

	@Column
	public Long SIZE_QTY_4;

	@Column
	public Long SIZE_QTY_5;

	@Column
	public Long SIZE_QTY_6;

	@Column
	public Long SIZE_QTY_7;

	@Column
	public Long SIZE_QTY_8;

	@Column
	public Long SIZE_QTY_9;

	@Column
	public Long SIZE_QTY_10;

	@Column
	public Long SIZE_QTY_11;

	@Column
	public Long SIZE_QTY_12;

	@Column
	public Long SIZE_QTY_13;

	@Column
	public Long SIZE_QTY_14;

	@Column
	public Long SIZE_QTY_15;

	@Column
	public Long SIZE_QTY_16;

	@Column
	public Long SIZE_QTY_17;

	@Column
	public Long SIZE_QTY_18;

	@Column
	public Long SIZE_QTY_19;

	@Column
	public Long SIZE_QTY_20;

	@Column
	public Long SIZE_QTY_21;

	@Column
	public Long SIZE_QTY_22;

	@Column
	public Long SIZE_QTY_23;

	@Column
	public Long SIZE_QTY_24;

	@Column
	public Long SIZE_QTY_25;

	@Column
	public Long SIZE_QTY_26;

	@Column
	public Long SIZE_QTY_27;

	@Column
	public Long SIZE_QTY_28;

	@Column
	public Long SIZE_QTY_29;

	@Column
	public Long SIZE_QTY_30;

	@Column
	public Long SIZE_QTY_31;

	@Column
	public Long SIZE_QTY_32;

	@Column
	public Long SIZE_QTY_33;

	@Column
	public Long SIZE_QTY_34;

	@Column
	public Long SIZE_QTY_35;

	@Column
	public Long SIZE_QTY_36;

	@Column
	public Long SIZE_QTY_37;

	@Column
	public Long SIZE_QTY_38;

	@Column
	public Long SIZE_QTY_39;

	@Column
	public Long SIZE_QTY_40;

	@Column
	public Long SIZE_QTY_41;

	@Column
	public Long SIZE_QTY_42;

	@Column
	public Long SIZE_QTY_43;

	@Column
	public Long SIZE_QTY_44;

	@Column
	public Long SIZE_QTY_45;

	@Column
	public Long SIZE_QTY_46;

	@Column
	public Long SIZE_QTY_47;

	@Column
	public Long SIZE_QTY_48;

	@Column
	public Long SIZE_QTY_49;

	@Column
	public Long SIZE_QTY_50;

	@Column
	public Long SIZE_TOTAL;

	@Column
	public String DEL_MODE;

	@Column
	public String BLOCK_NO;

	@Column
	public String REMARKS;

	@Column
	public Long SIZE_QTY_51;

	@Column
	public Long SIZE_QTY_52;

	@Column
	public Long SIZE_QTY_53;

	@Column
	public Long SIZE_QTY_54;

	@Column
	public Long SIZE_QTY_55;

	@Column
	public Long SIZE_QTY_56;

	@Column
	public Long SIZE_QTY_57;

	@Column
	public Long SIZE_QTY_58;

	@Column
	public Long SIZE_QTY_59;

	@Column
	public Long SIZE_QTY_60;

	@Column
	public Long SIZE_QTY_61;

	@Column
	public Long SIZE_QTY_62;

	@Column
	public Long SIZE_QTY_63;

	@Column
	public Long SIZE_QTY_64;

	@Column
	public Long SIZE_QTY_65;

	@Column
	public Long SIZE_QTY_66;

	@Column
	public Long SIZE_QTY_67;

	@Column
	public Long SIZE_QTY_68;

	@Column
	public Long SIZE_QTY_69;

	@Column
	public Long SIZE_QTY_70;

	@Column
	public Long SIZE_QTY_71;

	@Column
	public Long SIZE_QTY_72;

	@Column
	public Long SIZE_QTY_73;

	@Column
	public Long SIZE_QTY_74;

	@Column
	public Long SIZE_QTY_75;

	@Column
	public Long SIZE_QTY_76;

	@Column
	public Long SIZE_QTY_77;

	@Column
	public Long SIZE_QTY_78;

	@Column
	public Long SIZE_QTY_79;

	@Column
	public Long SIZE_QTY_80;

	@Column
	public Long SIZE_QTY_81;

	@Column
	public Long SIZE_QTY_82;

	@Column
	public Long SIZE_QTY_83;

	@Column
	public Long SIZE_QTY_84;

	@Column
	public Long SIZE_QTY_85;

	@Column
	public Long SIZE_QTY_86;

	@Column
	public Long SIZE_QTY_87;

	@Column
	public Long SIZE_QTY_88;

	@Column
	public Long SIZE_QTY_89;

	@Column
	public Long SIZE_QTY_90;

	@Column
	public Long SIZE_QTY_91;

	@Column
	public Long SIZE_QTY_92;

	@Column
	public Long SIZE_QTY_93;

	@Column
	public Long SIZE_QTY_94;

	@Column
	public Long SIZE_QTY_95;

	@Column
	public Long SIZE_QTY_96;

	@Column
	public Long SIZE_QTY_97;

	@Column
	public Long SIZE_QTY_98;

	@Column
	public Long SIZE_QTY_99;

	@Column
	public Long SIZE_QTY_100;

	@Column
	public Long SIZE_QTY_101;

	@Column
	public Long SIZE_QTY_102;

	@Column
	public Long SIZE_QTY_103;

	@Column
	public Long SIZE_QTY_104;

	@Column
	public Long SIZE_QTY_105;

	@Column
	public Long SIZE_QTY_106;

	@Column
	public Long SIZE_QTY_107;

	@Column
	public Long SIZE_QTY_108;

	@Column
	public Long SIZE_QTY_109;

	@Column
	public Long SIZE_QTY_110;

	@Column
	public Long SIZE_QTY_111;

	@Column
	public Long SIZE_QTY_112;

	@Column
	public Long SIZE_QTY_113;

	@Column
	public Long SIZE_QTY_114;

	@Column
	public Long SIZE_QTY_115;

	@Column
	public Long SIZE_QTY_116;

	@Column
	public Long SIZE_QTY_117;

	@Column
	public Long SIZE_QTY_118;

	@Column
	public Long SIZE_QTY_119;

	@Column
	public Long SIZE_QTY_120;

	@Column
	public Long SIZE_QTY_121;

	@Column
	public Long SIZE_QTY_122;

	@Column
	public Long SIZE_QTY_123;

	@Column
	public Long SIZE_QTY_124;

	@Column
	public Long SIZE_QTY_125;

	@Column
	public Long SIZE_QTY_126;

	@Column
	public Long SIZE_QTY_127;

	@Column
	public Long SIZE_QTY_128;

	@Column
	public Long SIZE_QTY_129;

	@Column
	public Long SIZE_QTY_130;

	@Column
	public Long SIZE_QTY_131;

	@Column
	public Long SIZE_QTY_132;

	@Column
	public Long SIZE_QTY_133;

	@Column
	public Long SIZE_QTY_134;

	@Column
	public Long SIZE_QTY_135;

	@Column
	public Long SIZE_QTY_136;

	@Column
	public Long SIZE_QTY_137;

	@Column
	public Long SIZE_QTY_138;

	@Column
	public Long SIZE_QTY_139;

	@Column
	public Long SIZE_QTY_140;

	@Column
	public Long SIZE_QTY_141;

	@Column
	public Long SIZE_QTY_142;

	@Column
	public Long SIZE_QTY_143;

	@Column
	public Long SIZE_QTY_144;

	@Column
	public Long SIZE_QTY_145;

	@Column
	public Long SIZE_QTY_146;

	@Column
	public Long SIZE_QTY_147;

	@Column
	public Long SIZE_QTY_148;

	@Column
	public Long SIZE_QTY_149;

	@Column
	public Long SIZE_QTY_150;

	@Column
	public Long SIZE_QTY_151;

	@Column
	public Long SIZE_QTY_152;

	@Column
	public Long SIZE_QTY_153;

	@Column
	public Long SIZE_QTY_154;

	@Column
	public Long SIZE_QTY_155;

	@Column
	public Long SIZE_QTY_156;

	@Column
	public Long SIZE_QTY_157;

	@Column
	public Long SIZE_QTY_158;

	@Column
	public Long SIZE_QTY_159;

	@Column
	public Long SIZE_QTY_160;

	@Column
	public Long SIZE_QTY_161;

	@Column
	public Long SIZE_QTY_162;

	@Column
	public Long SIZE_QTY_163;

	@Column
	public Long SIZE_QTY_164;

	@Column
	public Long SIZE_QTY_165;

	@Column
	public Long SIZE_QTY_166;

	@Column
	public Long SIZE_QTY_167;

	@Column
	public Long SIZE_QTY_168;

	@Column
	public Long SIZE_QTY_169;

	@Column
	public Long SIZE_QTY_170;

	@Column
	public Long SIZE_QTY_171;

	@Column
	public Long SIZE_QTY_172;

	@Column
	public Long SIZE_QTY_173;

	@Column
	public Long SIZE_QTY_174;

	@Column
	public Long SIZE_QTY_175;

	@Column
	public Long SIZE_QTY_176;

	@Column
	public Long SIZE_QTY_177;

	@Column
	public Long SIZE_QTY_178;

	@Column
	public Long SIZE_QTY_179;

	@Column
	public Long SIZE_QTY_180;

	@Column
	public Long SIZE_QTY_181;

	@Column
	public Long SIZE_QTY_182;

	@Column
	public Long SIZE_QTY_183;

	@Column
	public Long SIZE_QTY_184;

	@Column
	public Long SIZE_QTY_185;

	@Column
	public Long SIZE_QTY_186;

	@Column
	public Long SIZE_QTY_187;

	@Column
	public Long SIZE_QTY_188;

	@Column
	public Long SIZE_QTY_189;

	@Column
	public Long SIZE_QTY_190;

	@Column
	public Long SIZE_QTY_191;

	@Column
	public Long SIZE_QTY_192;

	@Column
	public Long SIZE_QTY_193;

	@Column
	public Long SIZE_QTY_194;

	@Column
	public Long SIZE_QTY_195;

	@Column
	public Long SIZE_QTY_196;

	@Column
	public Long SIZE_QTY_197;

	@Column
	public Long SIZE_QTY_198;

	@Column
	public Long SIZE_QTY_199;

	@Column
	public Long SIZE_QTY_200;
        
        @Column
	public Long DESTINATIONPORT_NO;
        
        @Column
        public Double RATE;

	
    //#IMPORT_SECTION# DESTINATIONPORT_NAME    

} 
