package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Actor;

public class CreateActorMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			Actor a1 = new Actor(null, "Ajay Devgan", null);
			Actor a2 = new Actor(null, "Tabu", null);
			Actor a3 = new Actor(null, "Akshaye Khanna", null);
			
			Transaction tx = session.beginTransaction();
				session.persist(a1);
				session.persist(a2);
				session.persist(a3);
			tx.commit();
			System.out.println("Actors created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
