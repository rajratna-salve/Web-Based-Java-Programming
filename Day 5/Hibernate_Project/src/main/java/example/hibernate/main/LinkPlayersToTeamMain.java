package example.hibernate.main;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.CricketPlayer;
import example.hibernate.entity.CricketTeam;

public class LinkPlayersToTeamMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			//Fetching the players to be linked
			CricketPlayer p1 = session.find(CricketPlayer.class, 1);
			CricketPlayer p2 = session.find(CricketPlayer.class, 2);
			CricketPlayer p3 = session.find(CricketPlayer.class, 3);
			CricketPlayer p4 = session.find(CricketPlayer.class, 4);
			CricketPlayer p5 = session.find(CricketPlayer.class, 5);
			CricketPlayer p6 = session.find(CricketPlayer.class, 6);
			
			//Fetching the teams to which players are to be linked
			CricketTeam t1 = session.find(CricketTeam.class, "IND");
			CricketTeam t2 = session.find(CricketTeam.class, "AUS");
			
			Transaction tx = session.beginTransaction();
				//Populating a list of indian players and setting it for team India
				List<CricketPlayer> indianPlayers = Arrays.asList(p1,p2,p3);
				t1.setPlayers(indianPlayers);
				//Adding remaining players into team Australia
				t2.addPlayer(p4);
				t2.addPlayer(p5);
				t2.addPlayer(p6);
			tx.commit();
			System.out.println("Cricket players linked to cricket teams...");			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
