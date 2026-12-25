package example.spring.rest.store;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import example.spring.rest.model.Movie;

public class MovieStore {
	
	private static Map<Integer, Movie> allMovies;
	
	static{
		
		allMovies =new HashMap<>();
		
		Movie m1 =new Movie(101,"Baby","Action",2014);
		Movie m2 =new Movie(102,"Dhamaal","Comedy",2012);
		Movie m3 =new Movie(103,"Raat","Horrer",1992);
		Movie m4 =new Movie(104,"Aitlift","Action",2019);
		Movie m5 =new Movie(105,"Dhurandhar","Action",2025);
		
		
		allMovies.put(m1.getMovieId(),m1);
		allMovies.put(m2.getMovieId(),m2);
		allMovies.put(m3.getMovieId(),m3);
		allMovies.put(m4.getMovieId(),m4);
		allMovies.put(m5.getMovieId(),m5);
	
		
	}
	public static Collection<Movie> retrieveAll() {
		
		return allMovies.values();
	
	}
	
	public static Movie retrieveOne(Integer movieId)
	{
		return allMovies.get(movieId);
	}
	
	public static void create(Movie newMovie) {
		allMovies.put(newMovie.getMovieId(), newMovie);
	}

}
