package example.hibernate.main;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.entity.Actor;
import example.hibernate.entity.Movie;

public class LinkActorsToMoviesMain {

	public static void main(String[] args) {
		try(
				SessionFactory factory = HibernateUtils.getSessionFactory();
				Session session = factory.openSession()
				){
			//Fetching the actors to be linked
			Actor ajay = session.find(Actor.class, 1);
			Actor tabu = session.find(Actor.class, 2);
			Actor akshaye = session.find(Actor.class, 3); 
			
			//Fetching the movies to which actors are to be linked
			Movie drishyam = session.find(Movie.class, 1);
			Movie drishyam2 = session.find(Movie.class, 2);
			Movie dhurandhar = session.find(Movie.class, 3);
			
			List<Actor> drishyamActors = Arrays.asList(ajay, tabu);
			List<Actor> drishyam2Actors = Arrays.asList(ajay, tabu, akshaye);
			
			Transaction tx = session.beginTransaction();
				drishyam.setActors(drishyamActors);
				drishyam2.setActors(drishyam2Actors);
				dhurandhar.addActor(akshaye);
			tx.commit();
			System.out.println("Actors linked to Movies...");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
