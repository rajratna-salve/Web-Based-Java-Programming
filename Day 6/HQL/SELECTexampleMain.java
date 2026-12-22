package example.hibernate.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.hibernate.bean.HibernateUtils;


public class SELECTexampleMain {

	public static void main(String[] args) {

	    try (
	        SessionFactory factory = HibernateUtils.getSessionFactory();
	        Session session = factory.openSession()
	    )
	    {
	        String hqlQuery = "select rb.title, rb.price from ReadingBook rb";

	        Query<Object[]> qrRef =
	            session.createQuery(hqlQuery, Object[].class);

	        List<Object[]> readingBookData = qrRef.list();

	        // Using Stream and Lambda Expression
	        readingBookData.stream().forEach(
	            data -> System.out.println(data[0] + " => " + data[1])
	        );
	    }
	    catch(Exception ex)
	    {
	        ex.printStackTrace();
	    }
	
	}

}
