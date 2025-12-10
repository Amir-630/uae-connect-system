/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.*;

/*
  Represents a community project that brings together contributors for social impact initiatives.
  Tracks project details, timeline, status, and participant management. Implements Identifiable
  interface for consistent identification across the system.
 */
public class CommunityProject_Sec22_G9 implements Identifiable_Sec22_G9 {
    private final String projectId;
    private String title;
    private String description;
    private ProjectCategory category;
    private String region;
    private Date startDate;
    private Date endDate;
    private ProjectStatus status;
    private List<String> participantIds;

    // Constructor initializes project with basic information and default values
    public CommunityProject_Sec22_G9(String projectId, String title, ProjectCategory category, String region) {
        this.projectId = projectId;
        this.title = title;
        this.category = category;
        this.region = region;
        this.status = ProjectStatus.ACTIVE; // Default to active status
        this.startDate = new Date(); // Set start date to current date
        this.participantIds = new ArrayList<>(); // Initialize empty participant list
    }

    // Getter and setter methods for project properties
    public String getProjectId() { return projectId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ProjectCategory getCategory() { return category; }
    public void setCategory(ProjectCategory category) { this.category = category; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }
    public List<String> getParticipantIds() { return participantIds; }
    
    // Implement Identifiable interface methods
    @Override
    public String getId() { return projectId; }
    
    @Override
    public String getName() { return title; }
    @Override
    public String getType() { return category.toString(); }
    
    // Add a participant to the project if not already present
    public void addParticipant(String contributorId) {
        if (!participantIds.contains(contributorId)) {
            participantIds.add(contributorId);
        }
    }

    // Remove a participant from the project
    public void removeParticipant(String contributorId) {
        participantIds.remove(contributorId);
    }

    // Check if a contributor is participating in this project
    public boolean hasParticipant(String contributorId) {
        return participantIds.contains(contributorId);
    }
    
    // Return a copy of the start date to maintain immutability
    @Override
    public Date getCreatedDate() { return new Date(startDate.getTime()); }
    
    // Required by Identifiable interface - no operation in this implementation
    @Override
    public void updateLastModified() { }

    // Equality based on project ID only
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CommunityProject_Sec22_G9 that = (CommunityProject_Sec22_G9) obj;
        return projectId.equals(that.projectId);
    }

    // String representation of the project
    @Override
    public String toString() {
        return title + " (" + category + ") - " + region;
    }
}

// Enum defining categories for community projects
enum ProjectCategory {
    EDUCATION, HEALTH, ENVIRONMENT, SOCIAL_WELFARE, CULTURAL, TECHNOLOGY, SPORTS
}

// Enum defining possible statuses for project lifecycle
enum ProjectStatus {
    PLANNING, ACTIVE, COMPLETED, CANCELLED
}
