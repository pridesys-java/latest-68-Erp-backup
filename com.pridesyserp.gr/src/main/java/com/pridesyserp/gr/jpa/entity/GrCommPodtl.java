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
@Table(name = "GR_COMM_PODTL")
public class GrCommPodtl extends Model {

    @Id
    @Column(updatable = false)
    public Long COMM_PODTL_NO;

    @Column
    public Long COMM_PO_NO;

    @Column
    public Long ORDERDTL_NO;

    @Column
    public Long PO_QTY;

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
    public Long AUTO_ORDER_ENTRY_FLAG;

    @Column
    public Date DEL_DATE;

    @Column
    public Double PO_RATE;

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
    public Long DELMODE_NO;

    @Column
    public Long ORDERPI_NO;

    @Transient
    public List<GrCommPosizedtl> GR_COMM_POSIZEDTL;

    //#IMPORT_SECTION#
}
