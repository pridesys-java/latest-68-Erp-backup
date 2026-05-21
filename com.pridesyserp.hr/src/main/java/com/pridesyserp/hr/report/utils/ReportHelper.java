
package com.pridesyserp.hr.report.utils;

/**
 *
 * @author sarker
 */
public class ReportHelper {

    private static final int MAX_SIZE = 1400;
    private static ReportHelper instance = new ReportHelper();

    protected ReportHelper() {
    }

    public static ReportHelper getInstance() {
        return instance;
    }

    public String formatClobData(String fieldString) {
        StringBuffer finalResult = new StringBuffer();
        int index = 0;

        if (fieldString.length() > MAX_SIZE) {
            int counter = fieldString.length() / MAX_SIZE;

            for (int i = 0; i < counter; i++) {
                finalResult.append(" to_clob('" + fieldString.substring(index, index + MAX_SIZE) + "')");
                if (i + 1 != counter) {
                    finalResult.append(" || ");
                }
                if (i + 1 == counter) {
                    finalResult.append("|| to_clob('" + fieldString.substring(index + MAX_SIZE, fieldString.length()) + "')");
                }
                index += MAX_SIZE;
            }

        } else {
            finalResult.append("'" + fieldString + "'");
        }
        return finalResult.toString();
    }
}
