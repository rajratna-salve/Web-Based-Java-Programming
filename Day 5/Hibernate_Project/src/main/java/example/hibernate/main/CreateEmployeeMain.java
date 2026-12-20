package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Employee;

public class CreateEmployeeMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			Employee e1 = new Employee(null, "Ankit Sharma", 63256.23f, null);
			Employee e2 = new Employee(null, "Sanjana Roy", 87545.66f, null);
			
			Transaction tx = session.beginTransaction();
				session.persist(e1);
				session.persist(e2);
			tx.commit();
			System.out.println("Employees created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
