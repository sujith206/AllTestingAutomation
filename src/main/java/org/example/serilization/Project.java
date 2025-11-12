package org.example.serilization;

import org.example.cucumberPractise.utilities.DriverFactory;

import java.util.List;

public class Project {
    private String projectId;
    private String name;
    private String status;
    private List<TeamMember> team;

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<TeamMember> getTeam() {
        return team;
    }

    public void setTeam(List<TeamMember> team) {
        this.team = team;
    }


}
