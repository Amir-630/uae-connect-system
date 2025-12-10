/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.*;

/*
  Represents a collaboration entity in a project management system.
  Tracks collaboration details including duration, type, strength metrics,
  interaction frequency, and shared resources between project participants.
  The class provides methods to calculate collaboration strength based on
  duration, interaction frequency, and resource sharing.
 */
public class Collaboration_Sec22_G9 {
    private final String projectId;
    private final String collaborationId;
    private Date startDate;
    private Date endDate;
    private CollaborationType type;
    private double strength;
    private int interactionFrequency;
    private List<String> sharedResources;

    // Constructor to initialize collaboration with basic information
    public Collaboration_Sec22_G9(String projectId, String collaborationId, CollaborationType type) {
        this.projectId = projectId;
        this.collaborationId = collaborationId;
        this.type = type;
        this.startDate = new Date(); // Set start date to current date
        this.strength = 0.5; // Default initial strength
        this.interactionFrequency = 1; // Start with one interaction
        this.sharedResources = new ArrayList<>(); // Initialize empty shared resources list
    }

    // Getter and setter methods for collaboration properties
    public String getProjectId() { return projectId; }
    public String getCollaborationId() { return collaborationId; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public CollaborationType getType() { return type; }
    public void setType(CollaborationType type) { this.type = type; }
    public double getStrength() { return strength; }
    public void setStrength(double strength) { this.strength = strength; }
    public int getInteractionFrequency() { return interactionFrequency; }
    public List<String> getSharedResources() { return sharedResources; }

    // Increment the interaction frequency counter
    public void incrementInteraction() { 
        this.interactionFrequency++; 
    }

    // Add a shared resource if it doesn't already exist in the list
    public void addSharedResource(String resource) {
        if (!sharedResources.contains(resource)) {
            sharedResources.add(resource);
        }
    }

    // Calculate collaboration strength based on duration, frequency, and shared resources
    public double calculateStrength() {
        double durationFactor = calculateDurationFactor();
        double frequencyFactor = Math.min(interactionFrequency / 10.0, 1.0); // Normalize frequency to 0-1 range
        double resourceFactor = Math.min(sharedResources.size() / 5.0, 1.0); // Normalize resources to 0-1 range
        
        // Weighted combination of factors: duration and frequency are most important
        return (durationFactor * 0.4 + frequencyFactor * 0.4 + resourceFactor * 0.2);
    }

    // Calculate duration factor based on collaboration length
    private double calculateDurationFactor() {
        if (endDate == null) return 0.3; // Ongoing collaboration gets base factor
        
        // Calculate duration in days
        long durationDays = (endDate.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24);
        if (durationDays < 30) return 0.3; // Short duration
        if (durationDays < 90) return 0.6; // Medium duration
        return 1.0; // Long duration
    }

    // Equality based on collaboration ID only
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Collaboration_Sec22_G9 that = (Collaboration_Sec22_G9) obj;
        return collaborationId.equals(that.collaborationId);
    }

    // Hash code based on collaboration ID for consistent hashing
    @Override
    public int hashCode() {
        return collaborationId.hashCode();
    }

    // String representation of the collaboration
    @Override
    public String toString() {
        return "Collaboration: " + collaborationId + " (Project: " + projectId + ")";
    }
}

// Enum defining different types of collaborations between contributors
enum CollaborationType {
    VOLUNTEERING, FUNDING, KNOWLEDGE_SHARING, RESOURCE_SHARING, JOINT_INITIATIVE
}
