package org.example.serilization;

import java.util.List;

public class RequestPayload {
    private User user;
    private List<Project> projects;
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }


}
