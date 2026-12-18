package com.rays.jdbc.st_user.preparedStatement;

import java.util.Iterator;
import java.util.List;

//import java.util.Date;

public class TestUserModel {
	public static void main(String[] args) throws Exception {

		// UserBean bean = new UserBean();
		// bean.setId(13);
//		bean.setFirstName("ramesh");      // for insert set values in columns  names  by creating UserBean obj 
//		bean.setLastName("sharma");
//		bean.setLogin("ramesh@gamil.com");  
//		bean.setPassword("ramm12345");
//		bean.setDob(new Date());

		// bean.setId(10); // for delete set the value of the id

		// bean.setId(12);
		// bean.setFirstName("aman"); // for update the database

		// UserModel model = new UserModel();
		// model.add(bean); // for insert
		// model.delete(bean); // for delete
		// model.update(bean); // for update
//        testFindByLogin();
//		testfindbyPk();
//	   testFindByAuthenticate();
	testSearch();
	}

	private static void testfindbyPk() throws Exception {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByPk(3); 
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println("------");
		} else {
			System.out.println("user not found");
		}

	}

	private static void testFindByLogin() throws Exception {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByLogin("neha.gupta@example.com");
		if (bean != null) {
			System.out.println(bean.getFirstName());
			System.out.println(bean.getId());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		 System.out.println("----------");
		} else {
			System.out.println("user not found");
		}
	}

	private static void testFindByAuthenticate() throws Exception {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		bean = model.authenticate("ananya.singh@example.com", "Ana!4567");
	 
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		} else {
			System.out.println("user not found");
		}
	
}
 private static void  testSearch() throws Exception{
  	 
   UserModel model = new UserModel();
   UserBean bean = new UserBean();
 //  bean.setFirstName("r");
  // bean.setLastName("Patel");
  // bean.setLogin("pr");
   bean.setPassword("p");
   List<UserBean> list = model.search(bean,1,5);
    System.out.println("list size: " + list.size()); 
    Iterator<UserBean> it = list.iterator();
    while(it.hasNext()) {
    	bean = it.next();
    	System.out.println(bean.getId());
		System.out.println(bean.getFirstName());
		System.out.println(bean.getLastName());
		System.out.println(bean.getLogin());
		System.out.println(bean.getPassword());
		System.out.println(bean.getDob());
		System.out.println("-------------");
    }
 
 
 
 
 
 
 
 
 }
}