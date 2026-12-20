package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.CricketPlayer;

public class CreateCricketPlayerMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			CricketPlayer p1 = new CricketPlayer(null, "Rohit Sharma");
			CricketPlayer p2 = new CricketPlayer(null, "Virat Kohli");
			CricketPlayer p3 = new CricketPlayer(null, "Jasprit Bumrah");
			CricketPlayer p4= new CricketPlayer(null, "Travis Head");
			CricketPlayer p5 = new CricketPlayer(null, "Glenn Maxwell");
			CricketPlayer p6 = new CricketPlayer(null, "Pat Cummins");
			
			Transaction tx = session.beginTransaction();
				session.persist(p1);
				session.persist(p2);
				session.persist(p3);
				session.persist(p4);
				session.persist(p5);
				session.persist(p6);
			tx.commit();
			System.out.println("Cricket Players created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}

}
