package com.liferay.wording.gate.demo;

public class DemoWidgetTitleTag extends IncludeTag {

	public String getTitle() {
		return HtmlUtil.escape(_title);
	}

	public void setTitle(String title) {
		_title = title;
	}

	private String _title;

}
