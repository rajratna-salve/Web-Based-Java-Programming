package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;

public class RetrieveReadingBookMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
				//Class<ReadingBook> entityType = ReadingBook.class;
				//Integer ID = 4;
				ReadingBook foundBook = session.find(ReadingBook.class, 4);
				if(foundBook != null)
					System.out.println(foundBook);
				else
					System.out.println("Reading book with given ID does not exist.");
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}





