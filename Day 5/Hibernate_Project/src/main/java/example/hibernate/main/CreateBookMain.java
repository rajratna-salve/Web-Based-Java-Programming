package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import example.hibernate.entity.Book;

public class CreateBookMain {

	public static void main(String[] args) {
		Session session = null;
		SessionFactory factory = null;
		
		try {
			Configuration conf = new Configuration().configure();
			factory = conf.buildSessionFactory();
			session = factory.openSession();
			
			Book myBook = new Book(105, "8 States", "Chetan Bhagat", 870.55f);
			Book myBook2 = new Book(106, "9 States", "Chetan Bhagat", 870.55f);
			
			Transaction tx = session.beginTransaction();
				session.persist(myBook);//SAVE (INSERT)
				session.persist(myBook2);
			tx.commit();
			System.out.println("Book created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		finally {
			session.close();
			factory.close();
		}
		

	}

}




