package com.pridesyserp.bi.report;

import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.constant.HorizontalAlignment;
import net.sf.dynamicreports.report.constant.VerticalTextAlignment;

import java.awt.*;

import static net.sf.dynamicreports.report.builder.DynamicReports.stl;

/**
 * Created by khirul on 8/10/2017.
 */
public class Styles {
	public static final StyleBuilder BOLD = stl.style().bold();

	public static final StyleBuilder RIGHT = stl.style().setHorizontalAlignment(HorizontalAlignment.RIGHT);
	public static final StyleBuilder CENTER = stl.style().setHorizontalAlignment(HorizontalAlignment.CENTER);
	public static final StyleBuilder LEFT = stl.style().setHorizontalAlignment(HorizontalAlignment.LEFT);
	public static final StyleBuilder JUSTIFIED = stl.style().setHorizontalAlignment(HorizontalAlignment.JUSTIFIED);

	public static final StyleBuilder FOOTER_RIGHT = stl.style(RIGHT).setBottomPadding(10).setLeftPadding(0)
			.setRightPadding(0).setTopBorder(stl.pen1Point());
	public static final StyleBuilder FOOTER_CENTER = stl.style(CENTER).setBottomPadding(10).setLeftPadding(0)
			.setRightPadding(0).setTopBorder(stl.pen1Point());
	public static final StyleBuilder FOOTER_LEFT = stl.style(LEFT).setBottomPadding(10).setLeftPadding(0)
			.setRightPadding(0).setTopBorder(stl.pen1Point());
	public static final StyleBuilder FOOTER_JUSTIFIED = stl.style(JUSTIFIED).setBottomPadding(10).setLeftPadding(0)
			.setRightPadding(0).setTopBorder(stl.pen1Point());
	public static final StyleBuilder AGGR_CELL_STYLE = stl.style().setBorder(stl.pen1Point());

	public static final StyleBuilder BOLD_CENTERED = stl.style(BOLD).setHorizontalAlignment(HorizontalAlignment.CENTER);
	public static final StyleBuilder C_HEADER_STYLE = stl.style(BOLD_CENTERED).setBorder(stl.penThin())
			.setBackgroundColor(Color.WHITE).setPadding(5);
	public static final StyleBuilder ALIGNMENT_LEFT = stl.style().setHorizontalAlignment(HorizontalAlignment.LEFT);
	public static final StyleBuilder PADDING_DEFAULT = stl.style().setPadding(5);
	public static final StyleBuilder PADDING_LEFT = stl.style().setLeftPadding(15).bold();
	public static final StyleBuilder PADDING_RIGHT = stl.style().setRightPadding(8).bold();
	public static final StyleBuilder FONT_HEADER = stl.style(BOLD).setFontSize(18);
	public static final StyleBuilder FONT_FOOTER = stl.style(CENTER).setFontSize(6);
	public static final StyleBuilder BOLD_FONT_FOOTER = stl.style(FONT_FOOTER).bold().setFontSize(9);
	public static final StyleBuilder CELL_CENTER = stl.style(CENTER).setVerticalTextAlignment(VerticalTextAlignment.TOP)
			.setBorder(stl.penThin()).setPadding(5).setBorder(stl.penThin());
	public static final StyleBuilder CELL_LEFT = stl.style(LEFT).setVerticalTextAlignment(VerticalTextAlignment.TOP)
			.setBorder(stl.penThin()).setPadding(5).setBorder(stl.penThin());
	public static final StyleBuilder CELL_RIGHT = stl.style(RIGHT).setVerticalTextAlignment(VerticalTextAlignment.TOP)
			.setBorder(stl.penThin()).setPadding(5).setBorder(stl.penThin());
	public static final StyleBuilder CELL_JUSTIFIED = stl.style(JUSTIFIED)
			.setVerticalTextAlignment(VerticalTextAlignment.TOP).setBorder(stl.penThin()).setPadding(5)
			.setBorder(stl.penThin());
	public static final StyleBuilder GROUP_HEADER_FONT = stl.style(CELL_CENTER).setFontSize(12);
	public static final StyleBuilder BORDER = stl.style(GROUP_HEADER_FONT).setBorder(stl.penThin());
	public static final StyleBuilder GROUP_HEADER = stl.style(BORDER).bold().setBackgroundColor(Color.LIGHT_GRAY)
			.setPadding(3);
	public static final StyleBuilder GROUP_LEFT_COLUMN_BORDER = stl.style(PADDING_DEFAULT)
			.setTopBorder(stl.pen1Point());
	public static final StyleBuilder GROUP_LEFT_LEFT_ALIGNMENT = stl.style(GROUP_LEFT_COLUMN_BORDER)
			.setVerticalTextAlignment(VerticalTextAlignment.TOP).setPadding(5)
			.setHorizontalAlignment(HorizontalAlignment.LEFT);
	public static final StyleBuilder GROUP_LEFT_RIGHT_ALIGNMENT = stl.style(GROUP_LEFT_COLUMN_BORDER)
			.setVerticalTextAlignment(VerticalTextAlignment.TOP).setPadding(5)
			.setHorizontalAlignment(HorizontalAlignment.RIGHT);
	public static final StyleBuilder GROUP_LEFT_CENTER_ALIGNMENT = stl.style(GROUP_LEFT_COLUMN_BORDER)
			.setVerticalTextAlignment(VerticalTextAlignment.TOP).setPadding(5)
			.setHorizontalAlignment(HorizontalAlignment.CENTER);
	public static final StyleBuilder GROUP_LEFT_JUSTIFIED_ALIGNMENT = stl.style(GROUP_LEFT_COLUMN_BORDER)
			.setVerticalTextAlignment(VerticalTextAlignment.TOP).setPadding(5)
			.setHorizontalAlignment(HorizontalAlignment.JUSTIFIED);
	public static final StyleBuilder REPORT_NAME_STYLE = stl.style(BOLD).setPadding(5);
	public static final StyleBuilder DATE_STYLE = stl.style(RIGHT).bold().setPadding(5);
	public static final StyleBuilder GROUP_BOTTOM_BORDER = stl.style().setTopBorder(stl.pen1Point());
}
