package com.rays.modules.DigitialLocker.preparedstatement;

public class TestUserModel {
	public static void main(String[] args) throws Exception{
		UserBean bean = new UserBean();
//		bean.setId(13);
//		bean.setBranchName("AB Road Branch");
//		bean.setLockerCode("DL-IND-013");
//		bean.setLockerSize("Medium");
//		bean.setLockerStatus("Available");
//		bean.setMonthlyRent(500.00);
       
		//bean.setId(3);
		bean.setId(4);
		bean.setMonthlyRent(56.66);
		UserModel model = new UserModel();
		//model.add(bean);
		//model.delete(bean);
		model.update(bean);
	}
}
