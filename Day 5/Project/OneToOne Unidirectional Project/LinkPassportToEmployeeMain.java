package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Employee;
import example.hibernate.entity.Passport;

public class LinkPassportToEmployeeMain {

	public static void main(String[] args) {

		
		try (
				SessionFactory factory =HibernateUtils.getSessionFactory();
				Session session =factory.openSession()

				)
		{
			//Fetching the Passport to be Linked
			
			Passport firstPpt = session.find(Passport.class,"PP1");
			Passport SecondPpt = session.find(Passport.class,"PP2");
			
			
			//Fetching the Employee to Which passports are to be linked
			
			Employee firstEmp = session.find(Employee.class,"1");
			Employee secondEmp = session.find(Employee.class,"2");
	
			 Transaction tx = session.beginTransaction();
			 
			 //Linking Passport to  Employee
			 firstEmp.setPassport(firstPpt);
			 secondEmp.setPassport(SecondPpt);
	         

	            tx.commit();

	            System.out.println("Employee & Passport Is Linked...");
		}
		
		catch(Exception ex) {
			
            ex.printStackTrace();
        }
	}

}
