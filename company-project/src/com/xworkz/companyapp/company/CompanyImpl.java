package com.xworkz.companyapp.company;

import com.xworkz.companyapp.constants.Domain;
import com.xworkz.companyapp.exception.*;
import com.xworkz.companyapp.project.Project;

public class CompanyImpl implements Company {

    public CompanyImpl(int size){
        projects = new Project[size];
    }
    public Project[] projects ;
    int index;

    @Override
    public boolean addProject(Project project){
        boolean isProjectAdded = false;
        try {
            if (project != null) {
                projects[index++] = project;
                isProjectAdded = true;
            } else {
                throw new ProjectNotAddedException("Invalid Project");
            }
        }catch (ProjectNotAddedException e){
            e.printStackTrace();
        }
        return isProjectAdded;
    }
    @Override
    public boolean updateBudgetByProjectName(String projectName,double updateBudget){
        boolean budgetUpdate = false;
        try {
            for (Project project : this.projects) {
                if (project.getProjectName().equals(projectName)) {
                    project.setBudget(updateBudget);
                    System.out.println("Update Budget");
                    budgetUpdate = true;
                } else {
                    throw new ProjectBudgetNotUpdateByProjectNameException("Project name is not found");
                }
            }
        }catch (ProjectBudgetNotUpdateByProjectNameException e){
            e.printStackTrace();
        }
        return budgetUpdate;
    }
    @Override
    public boolean updateProjectTeamSizeByProjectName(String projectName1, int updateTeamSize){
        boolean teamSizeUpdate = false;
        try {
            for (Project project : this.projects) {
                if (project.getProjectName().equals(projectName1)) {
                    project.setTeamSize(updateTeamSize);
                    System.out.println("Team size update");
                    teamSizeUpdate = true;
                } else {
                    throw new ProjectTeamSizeNotUpdateByProjectNameException("Project name is not found");
                }
            }
        }catch (ProjectTeamSizeNotUpdateByProjectNameException e){
            e.printStackTrace();
        }
        return teamSizeUpdate;
    }
    @Override
    public boolean updateProjectDeadlineByProjectId(int projectId, String updateDeadLine){
        boolean deadLineUpdate = false;
    try {
        for (Project project : this.projects) {
            if (project.getProjectId() == projectId) {
                project.setDeadLine(updateDeadLine);
                System.out.println("Project dead line update");
                deadLineUpdate = true;
            } else {
                throw new ProjectDeadLineNotUpdateByIdException("Project id is not found");
            }
        }
    }catch (ProjectDeadLineNotUpdateByIdException e){
        e.printStackTrace();
    }
        return deadLineUpdate;
    }
    @Override
    public boolean updateProjectManagerByProjectName(String projectName2, String updateProjectManager){
        boolean projectManagerUpdate = false;
    try {
        for (Project project : this.projects) {
            if (project.getProjectName().equals(projectName2)) {
                project.setProjectManager(updateProjectManager);
                System.out.println("Project manager update");
                projectManagerUpdate = true;
            } else {
                throw new ProjectManagerNotUpdateByProjectNameException("Project manager is not found");
            }
        }
    }catch (ProjectManagerNotUpdateByProjectNameException e){
        e.printStackTrace();
    }
        return projectManagerUpdate;
    }
    @Override
    public String getProjectNameById(int projectId1){
        String projectName = null;
        try {
            for (Project project : this.projects) {
                if (project.getProjectId() == projectId1) {
                    projectName = project.getProjectName();
                } else {
                    throw new ProjectNameNotGetByProjectIdException("Project Name is not found with project id");
                }
            }
        }catch (ProjectNameNotGetByProjectIdException e){
            e.printStackTrace();
        }
        return  projectName;
    }
    @Override
    public String getProjectManagerByDomain(Domain domain){
        String projectManager = null;
        try {
            for (Project project : this.projects) {
                if (project.getDomain().equals(domain)) {
                    projectManager = (project.getProjectManager());
                } else {
                    throw new ProjectManagerNotGetByDomainException("Project manager is not found with project domain");
                }
            }
        }catch (ProjectManagerNotGetByDomainException e){
            e.printStackTrace();
        }
        return projectManager;
    }
    @Override
    public String getClientNameByProjectName(String projectName3){
        String clientName = null;
    try{
        for (Project project : this.projects){
            if (project.getProjectName().equals(projectName3)){
                return project.getClientName();
            }else{
                throw new ProjectClientNameNotGetByProjectNameException("Project client name not found with project name");
            }
        }
        }catch (ProjectClientNameNotGetByProjectNameException e){
        e.printStackTrace();
    }
        return clientName;
    }
    @Override
    public double getBudgetByProjectId(int projectId2){
        double budget = 0.0;
    try {
        for (Project project : this.projects) {
            if (project.getProjectId() == projectId2) {
                return project.getBudget();
            } else {
                throw new ProjectBudgetNotGetByProjectIdException("Project budget  not found with project id");
            }
        }
    }catch (ProjectBudgetNotGetByProjectIdException e){
        e.printStackTrace();
    }
        return budget;
    }
    @Override
    public String  getDeadLineByProjectName(String projectName4){
        String deadLine = null;
    try {
        for (Project project : this.projects) {
            if (project.getProjectName().equals(projectName4)) {
                return project.getDeadLine();
            } else {
                throw new ProjectDeadLineNotGetByProjectNameException("Project dade line not found with project name");
            }
        }
    }catch (ProjectDeadLineNotGetByProjectNameException e){
        e.printStackTrace();
    }
        return deadLine;
    }
    @Override
    public int getTeamSizeByProjectId(int projectId3){
        int teamSize = 0;
    try {
        for (Project project : this.projects) {
            if (project.getProjectId() == projectId3) {
                return project.getTeamSize();
            } else {
                throw new ProjectTeamSizeNotGetByProjectIdException("Project team size not found with project id");
            }
        }
    }catch (ProjectTeamSizeNotGetByProjectIdException e){
        e.printStackTrace();
    }
        return teamSize;
    }
    @Override
    public void getProject(){
        System.out.println("List of projects are : "+projects.length);
        for (Project project:projects){
            System.out.println("Project id: "+project.getProjectId());
            System.out.println("Project name: "+project.getProjectName());
            System.out.println("Project client Name: "+project.getClientName());
            System.out.println("Project domain: "+project.getDomain());
            System.out.println("Project team size: "+project.getTeamSize());
            System.out.println("Project manager: "+project.getProjectManager());
            System.out.println("Project budget: "+project.getBudget());
            System.out.println("Project deadLine: "+project.getDeadLine());
            System.out.println("");
        }
    }

   /* Project project;
    public boolean addProject(Project project){
        boolean isProjectAdded = false;
        boolean isProjectInfoValid = false;

        ProjectValidator projectValidator = new ProjectValidator();
        isProjectInfoValid = projectValidator.validateProjectInfo(project);

        if (isProjectInfoValid){
            this.project = project;
            isProjectAdded = true;
        }
        return isProjectAdded;
    }
    public void getProjectInfo(){
        System.out.println("Project id: "+project.getProjectId());
        System.out.println("Project name: "+project.getProjectName());
        System.out.println("Project client Name: "+project.getClientName());
        System.out.println("Project domain: "+project.getDomain());
        System.out.println("Project team size: "+project.getTeamSize());
        System.out.println("Project manager: "+project.getProjectManager());
        System.out.println("Project budget: "+project.getBudget());
        System.out.println("Project deadLine: "+project.getDeadLine());
    }*/
}
