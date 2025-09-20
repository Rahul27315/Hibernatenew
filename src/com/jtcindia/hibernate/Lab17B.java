package com.jtcindia.hibernate;
public class Lab17B {
	public static void main(String[] args) {
		CustomerDAO cdao=DAOFactory.getCustomerDAO();
		Customer cto=new Customer(1,"Payal","payal@gmail",22222,"Patna",25000,"active");
		cdao.updateCustomer(cto);
	}
}
