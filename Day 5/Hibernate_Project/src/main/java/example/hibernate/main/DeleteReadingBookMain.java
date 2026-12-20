package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;

public class DeleteReadingBookMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
				
				ReadingBook foundBook = session.find(ReadingBook.class, 5);
				if(foundBook != null) {
					Transaction tx = session.beginTransaction();
						session.remove(foundBook);
					tx.commit();
					System.out.println("Reading book deleted...");
				}					
				else
					System.out.println("Reading book with given ID does not exist.");
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}





