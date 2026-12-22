package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.ReadingBook;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;


public class CriteriaAPIExampleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (
	            SessionFactory factory = HibernateUtils.getSessionFactory();
	            Session session = factory.openSession()

	        ){
			
			CriteriaBuilder crBuilder =  session.getCriteriaBuilder();
			
			crBuilder.createQuery(ReadingBook.class);
			
			CriteriaQuery<ReadingBook> crQuery =
					crBuilder.createQuery(ReadingBook.class);
			
			Root<ReadingBook> appRoot = crQuery.from(ReadingBook.class);
			
			crQuery = crQuery.select(appRoot);
			
			session.createQuery(crQuery).list().
			stream().forEach(System.out::println);
			
			}
	      
	        catch(Exception ex)

	        {

	            ex.printStackTrace();

	        }

	}

}
