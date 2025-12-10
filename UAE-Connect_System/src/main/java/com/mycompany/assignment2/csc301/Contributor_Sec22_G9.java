/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.*;

/*
  Abstract base class representing a contributor in the community collaboration system.
  Provides common functionality for all contributor types including interest matching,
  compatibility calculation, and basic profile management. Specific contributor types
  should extend this class and implement the abstract influence score calculation.
 */
public abstract class Contributor_Sec22_G9 {
    private final String id;
    private String name;
    private ContributorType type;
    private String region;
    private List<String> associatedProjects;
    private Date registrationDate;
    private List<String> interests;
    private int satisfactionScore;

    // Constructor initializes contributor with basic profile information
    public Contributor_Sec22_G9(String id, String name, ContributorType type, String region) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.region = region;
        this.associatedProjects = new ArrayList<>(); // Initialize empty project list
        this.registrationDate = new Date(); // Set registration to current date
        this.interests = new ArrayList<>(); // Initialize empty interests list
        this.satisfactionScore = 5; // Default neutral satisfaction score (scale 1-10)
    }

    // Getter and setter methods for contributor properties
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public ContributorType getType() { return type; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public List<String> getAssociatedProjects() { return associatedProjects; }
    public Date getRegistrationDate() { return registrationDate; }
    public List<String> getInterests() { return interests; }
    public int getSatisfactionScore() { return satisfactionScore; }
    public void setSatisfactionScore(int score) { this.satisfactionScore = score; }

    // Add an interest to the contributor's profile (case-insensitive)
    public void addInterest(String interest) {
        String lowerInterest = interest.toLowerCase();
        if (!interests.contains(lowerInterest)) {
            interests.add(lowerInterest);
        }
    }

    // Check if contributor has a specific interest (case-insensitive)
    public boolean hasInterest(String interest) {
        return interests.contains(interest.toLowerCase());
    }

    // Calculate compatibility score between this contributor and another
    public double calculateCompatibility(Contributor_Sec22_G9 other) {
        double interestMatch = calculateInterestMatch(other);
        double regionMatch = this.region.equals(other.region) ? 1.0 : 0.3; // Higher score for same region
        double typeCompatibility = calculateTypeCompatibility(other);
        
        // Weighted combination: interests most important, then region, then type
        return interestMatch * 0.5 + regionMatch * 0.3 + typeCompatibility * 0.2;
    }

    // Calculate interest match using Jaccard similarity
    private double calculateInterestMatch(Contributor_Sec22_G9 other) {
        if (this.interests.isEmpty() || other.interests.isEmpty()) return 0.5; // Default for empty interests
        
        int commonInterests = 0;
        for (String interest : this.interests) {
            if (other.interests.contains(interest)) {
                commonInterests++;
            }
        }
        
        int totalInterests = this.interests.size() + other.interests.size() - commonInterests;
        return totalInterests == 0 ? 0 : (double) commonInterests / totalInterests;
    }

    // Calculate compatibility based on contributor types
    public double calculateTypeCompatibility(Contributor_Sec22_G9 other) {
        // Define compatibility between different contributor types
        List<ContributorType> individualCompatible = Arrays.asList(
            ContributorType.NGO, ContributorType.SCHOOL, ContributorType.CORPORATE
        );
        List<ContributorType> ngoCompatible = Arrays.asList(
            ContributorType.INDIVIDUAL, ContributorType.SCHOOL, ContributorType.GOVERNMENT
        );
        List<ContributorType> schoolCompatible = Arrays.asList(
            ContributorType.INDIVIDUAL, ContributorType.NGO, ContributorType.GOVERNMENT
        );
        List<ContributorType> governmentCompatible = Arrays.asList(
            ContributorType.NGO, ContributorType.SCHOOL, ContributorType.CORPORATE
        );
        List<ContributorType> corporateCompatible = Arrays.asList(
            ContributorType.INDIVIDUAL, ContributorType.GOVERNMENT, ContributorType.NGO
        );

        // Get compatible types for this contributor
        List<ContributorType> compatibleTypes;
        switch (this.type) {
            case INDIVIDUAL: compatibleTypes = individualCompatible; break;
            case NGO: compatibleTypes = ngoCompatible; break;
            case SCHOOL: compatibleTypes = schoolCompatible; break;
            case GOVERNMENT: compatibleTypes = governmentCompatible; break;
            case CORPORATE: compatibleTypes = corporateCompatible; break;
            default: compatibleTypes = new ArrayList<>();
        }

        // Return high score if types are compatible, medium score otherwise
        return compatibleTypes.contains(other.type) ? 1.0 : 0.5;
    }

    // Abstract method to be implemented by subclasses for type-specific influence calculation
    public abstract double calculateInfluenceScore();

    // Equality based on contributor ID only
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contributor_Sec22_G9 that = (Contributor_Sec22_G9) obj;
        return id.equals(that.id);
    }

    // String representation of the contributor
    @Override
    public String toString() {
        return name + " (" + type + ") - " + region;
    }
}

// Enum defining different types of contributors in the system
enum ContributorType {
    INDIVIDUAL, NGO, SCHOOL, GOVERNMENT, CORPORATE
}