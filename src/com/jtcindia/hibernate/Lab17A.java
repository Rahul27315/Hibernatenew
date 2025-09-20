package com.jtcindia.hibernate;
public class Lab17A {
	public static void main(String[] args) {
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		Customer cto=new Customer("Rahul","rahul@gmail",11111,"Noida",15000,"active");
		cdao.addCustomer(cto);
	}
}
