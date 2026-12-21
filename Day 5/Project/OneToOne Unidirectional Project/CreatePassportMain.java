package example.hibernate.main;

import java.time.LocalDate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Passport;


public class CreatePassportMain {

	public static void main(String[] args) {
		
		
		try (
				SessionFactory factory =HibernateUtils.getSessionFactory();
				Session session =factory.openSession()

			)
		{
		
			Passport  p1= 
					new Passport("PP1", "Raj Salve", LocalDate.of(2028,5,12));
			
			Passport  p2= 
					new Passport("PP2", "Rajesh Khanna", LocalDate.of(2030,11,21));
			 Transaction tx = session.beginTransaction();

	          session.persist(p1);
	          session.persist(p2);

	            tx.commit();

	            System.out.println("Passports Created..");
	            
		}
		
		catch(Exception ex) 
		{
            ex.printStackTrace();
        }

	}

}
