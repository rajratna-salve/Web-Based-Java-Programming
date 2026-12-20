package example.hibernate.entity;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "CricketTeam_Master")
public class CricketTeam {
	@Id
	@Column(name = "team_id")
	private String teamId;
	@Column(name = "team_name")
	private String name;
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "team_id")//This is the foreign key column from CricketPlayer_Master referring to Primary Key of CricketTeam_Master
	private Collection<CricketPlayer> players;
	public CricketTeam() {
		// TODO Auto-generated constructor stub
	}
	public CricketTeam(String teamId, String name, Collection<CricketPlayer> players) {
		super();
		this.teamId = teamId;
		this.name = name;
		this.players = players;
	}
	public String getTeamId() {
		return teamId;
	}
	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Collection<CricketPlayer> getPlayers() {
		return players;
	}
	public void setPlayers(Collection<CricketPlayer> players) {
		this.players = players;
	}
	
	public void addPlayer(CricketPlayer player) {
		players.add(player);
	}
	

}
