package com.rays.jdbc.marksheet.preparedstatement;

public class TestUserModel {
	public static void main(String[] args) throws Exception{
           testFindByRollno();
	}

	private static void testFindByRollno() throws Exception {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByRollno(5);
		if (bean != null) {
			System.out.println(bean.getRollno());
			System.out.println(bean.getName());
			System.out.println(bean.getPhysics());
			System.out.println(bean.getMaths());
			System.out.println(bean.getChemistry());
		}  else {
			System.out.println("user not found");
		}
	}

}
