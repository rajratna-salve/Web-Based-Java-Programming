package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Movie;

public class CreateMovieMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			Movie m1 = new Movie(null, "Drishyam", null);
			Movie m2 = new Movie(null, "Drishyam 2", null);
			Movie m3 = new Movie(null, "Dhurandhar", null);
			
			Transaction tx = session.beginTransaction();
				session.persist(m1);
				session.persist(m2);
				session.persist(m3);
			tx.commit();
			System.out.println("Movies created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}




