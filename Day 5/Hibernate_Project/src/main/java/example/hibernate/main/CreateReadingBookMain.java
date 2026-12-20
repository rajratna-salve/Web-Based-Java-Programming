package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;

public class CreateReadingBookMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			ReadingBook book = 
					new ReadingBook(null, "You can win", "Shiv Khera", 430);
			Transaction tx = session.beginTransaction();
				session.persist(book);
			tx.commit();
			System.out.println("Reading book created.");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}





