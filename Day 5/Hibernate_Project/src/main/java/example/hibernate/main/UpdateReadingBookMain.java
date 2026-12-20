package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;

public class UpdateReadingBookMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
				
				ReadingBook foundBook = session.find(ReadingBook.class, 4);
				if(foundBook != null) {
					Transaction tx = session.beginTransaction();
						foundBook.setAuthor("Mrs.Sudha Murhty");
						foundBook.setPrice(800);
					tx.commit();
					System.out.println("Reading book updated...");
				}					
				else
					System.out.println("Reading book with given ID does not exist.");
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}





