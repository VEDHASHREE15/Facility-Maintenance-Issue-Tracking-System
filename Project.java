package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int projectId;

    private String projectName;
    private String description;
    private String status;

    
    public int getProjectId() 
      { 
        return projectId; 
      }
    public void setProjectId(int projectId)
      { 
        this.projectId = projectId; 
      }

    public String getProjectName() 
      {
         return projectName; 
      }
    public void setProjectName(String projectName)
       { 
        this.projectName = projectName;
       }

    public String getDescription() 
      { 
        return description;
     }
    public void setDescription(String description)
       { 
        this.description = description; 
       }

    public String getStatus()
       { 
          return status; 
        }
    public void setStatus(String status)
       { 
        this.status = status; 
        }
}
