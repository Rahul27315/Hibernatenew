package com.jtcindia.hibernate;
public class Lab17D {
	public static void main(String[] args) {
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		Customer cto=cdao.getCustomerByCid(2);
		System.out.println(cto);
	}
}
