package com.jtcindia.hibernate;
public class DAOFactory {
    static CustomerDAO customerDAO;
    static {        
        HibernateTemplate htemp = new HibernateTemplate(); 
        customerDAO = new HibernateCustomerDAO(htemp); 
    }
    public static CustomerDAO getCustomerDAO() {
        return customerDAO;
    }
}
