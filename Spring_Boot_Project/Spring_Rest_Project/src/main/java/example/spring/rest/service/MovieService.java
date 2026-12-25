package example.spring.rest.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.model.Movie;
import example.spring.rest.repo.MovieRepository;

@Service  // Marks this class as Service
public class MovieService {
	
	@Autowired
	private MovieRepository movieRepo;
	
	public Collection<Movie> retrieveAll(){
		
		Collection<Movie> allMovies =	movieRepo.retrieveAll();
		
		allMovies.stream().forEach(movie ->{
		
				movie.setTitle(movie.getTitle().toUpperCase());
		
			}
		);
	
		return allMovies;
	}
	
	public Movie retrieveOne(Integer movieId) {
		
		Movie founMovie = null;
		Movie foundMovie = movieRepo.retrieveOne(movieId);
		
		if(foundMovie != null)
			foundMovie.setTitle(foundMovie.getTitle().toUpperCase());
		
		return foundMovie;
	}
	
	public void create(Movie newMovie) {
		movieRepo.create(newMovie);
	}
}


