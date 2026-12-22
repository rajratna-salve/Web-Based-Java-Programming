package example.hibernate.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;

public class FROMexampleMain {

	public static void main(String[] args) {

	    try (
	        SessionFactory factory = HibernateUtils.getSessionFactory();
	        Session session = factory.openSession()
	    )
	    {
	        String hqlQuery = "from ReadingBook rb";

	        Query<ReadingBook> qrRef =
	            session.createQuery(hqlQuery, ReadingBook.class);

	        List<ReadingBook> allReadingBook = qrRef.list();

	        // Using a stream and Method Reference
	        allReadingBook.stream().forEach(System.out::println);

	        // Using a stream and Lambda Expression
	        System.out.println("================================================");

	        allReadingBook.stream().forEach(
	            rb -> System.out.println(rb.getTitle())
	        );
	    }
	    catch(Exception ex)
	    {
	        ex.printStackTrace();
	    }
	}

	}















