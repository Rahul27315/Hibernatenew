package com.jtcindia.hibernate;
public class HibernateCustomerDAO implements CustomerDAO{
	HibernateTemplate htemp=null;
	public HibernateCustomerDAO(HibernateTemplate htemp) {
		this.htemp=htemp;
	}
	@Override
	public void addCustomer(Customer cto) {
		Customer cust=new Customer(cto.getCname(),cto.getEmail(),cto.getPhone(),cto.getCity(),cto.getBal(),cto.getStatus());
		htemp.save(cust);		
	}
	@Override
	public void updateCustomer(Customer cto) {
		Customer cust=new Customer(cto.getCid(),cto.getCname(),cto.getEmail(),cto.getPhone(),cto.getCity(),cto.getBal(),cto.getStatus());
		htemp.update(cust);		
	}
	@Override
	public void deleteCustomer(int cid) {
		htemp.delete(Customer.class,cid);		
	}

	@Override
	public Customer getCustomerByCid(int cid) {
		Customer cust=(Customer) htemp.load(Customer.class,cid);
		Customer cto=new Customer(cust.getCid(),cust.getCname(),cust.getEmail(),cust.getPhone(),cust.getCity(),cust.getBal(),cust.getStatus());		
		return cto;
	}	
}
