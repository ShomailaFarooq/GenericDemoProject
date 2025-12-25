package com.demo.beans;

import java.util.ArrayList;
import java.util.List;

public class Team {
	
	private String name;
	private List<Player> players=new ArrayList<>();
	public Team(String name) {
		super();
		this.name = name;
		this.players = new ArrayList<>();
	}
	public Team(String name, List<Player> players) {
		super();
		this.name = name;
		this.players = players;
	}

	public void addplayer(Player p) {
		players.add(p);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Player> getPlayers() {
		return players;
	}

	public void setPlayers(List<Player> players) {
		this.players = players;
	}


}
