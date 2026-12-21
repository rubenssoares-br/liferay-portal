package com.liferay.wording.gate.demo;

public class DemoWidgetServiceImpl extends DemoWidgetServiceBaseImpl {

	@Override
	public DemoWidget getDemoWidget(long demoWidgetId) throws PortalException {
		_demoWidgetModelResourcePermission.check(
			getPermissionChecker(), demoWidgetId, ActionKeys.VIEW);

		return demoWidgetLocalService.getDemoWidget(demoWidgetId);
	}

	private ModelResourcePermission<DemoWidget>
		_demoWidgetModelResourcePermission;

}
