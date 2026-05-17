package com.example.spring.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;


public class SaveTeamRequest {

    private String username;

    @JsonProperty("nenomons")
    private List<NenomonDTO> team;

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public List<NenomonDTO> getTeam() { return team; }

    public void setTeam(List<NenomonDTO> team) { this.team = team; }
}