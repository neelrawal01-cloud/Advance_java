package com.rays.modules.RepairRequest.prpearedstatement;

public class TestUserModel {
	public static void main(String[] args) throws Exception {
		UserBean bean = new UserBean();
		bean.setDeviceBrand("MacBook Air M2");
		bean.setId(11);
		bean.setDeviceName("Apple");
		bean.setProblemDescription("Power LED blinking red and TV will not turn on");
		bean.setRepairCost(45.78);
		bean.setRepairStatus("In Progress");

		UserModel model = new UserModel();

		model.add(bean);

	}
}
