package com.jtcindia.hibernate;
public class Lab17C {
	public static void main(String[] args) {
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		cdao.deleteCustomer(1);
	}
}
