package example.hibernate.entity;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "Movie_Master")
public class Movie {//This is the OWNING side
	@Id
	@Column(name = "movie_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer movieId;
	@Column(name = "movie_title", length = 40)
	private String title;
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
			name = "Movies_Actors",
			joinColumns = {@JoinColumn(name = "movie_id")},//Specifies foreign key column referring to primary key of OWNING side table
			inverseJoinColumns = {@JoinColumn(name = "actor_id")}//Specifies foreign key column referring to primary key of INVERSE side table
			)
	private Collection<Actor> actors;
	public Movie() {
		// TODO Auto-generated constructor stub
	}
	public Movie(Integer movieId, String title, Collection<Actor> actors) {
		super();
		this.movieId = movieId;
		this.title = title;
		this.actors = actors;
	}
	public Integer getMovieId() {
		return movieId;
	}
	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public Collection<Actor> getActors() {
		return actors;
	}
	public void setActors(Collection<Actor> actors) {
		this.actors = actors;
		for(Actor eachActor : actors) {//Setting other end of the association
			eachActor.getMovies().add(this);
		}
	}
	public void addActor(Actor actor) {
		actors.add(actor);
		actor.getMovies().add(this);//Setting other end of the association
	}
	

}





