package example.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.CricketTeam;

public class CreateCricketTeamMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			CricketTeam teamInd = new CricketTeam("IND", "India", null);
			CricketTeam teamAus = new CricketTeam("AUS", "Australia", null);
			
			Transaction tx = session.beginTransaction();
				session.persist(teamInd);
				session.persist(teamAus);
			tx.commit();
			System.out.println("Cricket Teams created...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
