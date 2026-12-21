package com.liferay.wording.gate.demo;

public class DemoWidgetResourceImpl extends BaseDemoWidgetResourceImpl {

	@Override
	public DemoWidget getDemoWidget(Long demoWidgetId) throws Exception {
		if (contextUser.isGuestUser()) {
			throw new PrincipalException.MustBeAuthenticated(
				contextUser.getUserId());
		}

		return _toDemoWidget(
			_demoWidgetService.getDemoWidget(demoWidgetId));
	}

}
