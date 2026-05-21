package com.pridesyserp.hr.dto;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author Md. Meher Dewan on 18 Feb 2025
 */

public class Hr1027MassDto extends Model {
    public Long LEAVE_NO;
    public Date START_DATE;
    public String END_DATE;
    public List<Hr1027Emp> EMP_ID_LIST;

    public static class Hr1027Emp {  // Add 'static' keyword here
        public String EMP_ID;
    }
}
