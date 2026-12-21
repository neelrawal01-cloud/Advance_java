package com.rays.jdbc.bundle;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class TestMultiLangBundle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("select your language hindi or english");
		String locale = sc.next();
		ResourceBundle rb = ResourceBundle.getBundle("com.rays.jdbc.bundle.app", new Locale(locale));

		System.out.println(rb.getString("greetings"));

	}
}
