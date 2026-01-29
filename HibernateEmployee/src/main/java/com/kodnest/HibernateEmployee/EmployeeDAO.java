package com.kodnest.HibernateEmployee;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EmployeeDAO {

    public void save(Employee emp) {
        Session session = App.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(emp);
        tx.commit();
        session.close();
    }

    public Employee getById(int id) {
        Session session = App.getFactory().openSession();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }

    public List<Employee> getAll() {
        Session session = App.getFactory().openSession();
        List<Employee> list =
                session.createQuery("from Employee", Employee.class).list();
        session.close();
        return list;
    }

    public boolean deleteById(int id) {
        Session session = App.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            session.delete(emp);
            tx.commit();
            session.close();
            return true;
        }
        tx.commit();
        session.close();
        return false;
    }

    public boolean update(Employee emp) {
        Session session = App.getFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(emp);
        tx.commit();
        session.close();
        return true;
    }
}
