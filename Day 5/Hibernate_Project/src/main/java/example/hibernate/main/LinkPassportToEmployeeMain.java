package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Employee;
import example.hibernate.entity.Passport;

public class LinkPassportToEmployeeMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			//Fetching the passports to be linked
			Passport firstPpt = session.find(Passport.class, "PP1");
			Passport secondPpt = session.find(Passport.class, "PP2");
			
			//Fetching the employees to which passports are to be linked
			Employee firstEmp = session.find(Employee.class, 1);
			Employee secondEmp = session.find(Employee.class, 2);
			
			Transaction tx = session.beginTransaction();
				//Linking passports to employees
				firstEmp.setPassport(firstPpt);
				secondEmp.setPassport(secondPpt);
			tx.commit();
			System.out.println("Passports linked to Employees...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}






