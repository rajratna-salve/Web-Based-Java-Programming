package example.spring.rest.repo;

import java.util.Collection;

import org.springframework.stereotype.Repository;

import example.spring.rest.model.Movie;
import example.spring.rest.store.MovieStore;

@Repository//Marks this class As Repository
public class MovieRepository {
	
	public Collection<Movie> retrieveAll(){
		
		
		return MovieStore.retrieveAll();
		
	}
	
	public Movie retrieveOne(Integer movieId) {
		return MovieStore.retrieveOne(movieId);
	}
	
	
	public void create(Movie newMovie) {
		MovieStore.create(newMovie);
	}


}
