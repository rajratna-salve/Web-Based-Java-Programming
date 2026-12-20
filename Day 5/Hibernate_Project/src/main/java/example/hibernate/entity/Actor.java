package example.hibernate.entity;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "Actor_Master")
public class Actor {//This is the INVERSE side
	@Id
	@Column(name = "actor_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer actorId;
	@Column(name = "actor_name", length = 30)
	private String name;
	@ManyToMany(cascade = CascadeType.ALL, mappedBy = "actors")
	private Collection<Movie> movies;
	public Actor() {
		// TODO Auto-generated constructor stub
	}
	public Actor(Integer actorId, String name, Collection<Movie> movies) {
		super();
		this.actorId = actorId;
		this.name = name;
		this.movies = movies;
	}
	public Integer getActorId() {
		return actorId;
	}
	public void setActorId(Integer actorId) {
		this.actorId = actorId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Collection<Movie> getMovies() {
		return movies;
	}
	public void setMovies(Collection<Movie> movies) {
		this.movies = movies;
	}
}
