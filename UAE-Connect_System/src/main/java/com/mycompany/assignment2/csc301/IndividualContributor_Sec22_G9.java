/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

/*
  Represents an individual contributor in the UAE Connect system.
  Extends the base Contributor class with individual-specific properties
  like expertise area and volunteer hours tracking.
 */
public class IndividualContributor_Sec22_G9 extends Contributor_Sec22_G9 {
    private String expertise;
    private int hoursVolunteered;

    // Constructor initializes individual contributor with specific expertise
    public IndividualContributor_Sec22_G9(String id, String name, String region, String expertise) {
        super(id, name, ContributorType.INDIVIDUAL, region);
        this.expertise = expertise;
        this.hoursVolunteered = 0; // Initialize with zero volunteer hours
    }

    // Getter and setter methods for individual-specific properties
    public String getExpertise() { return expertise; }
    public void setExpertise(String expertise) { this.expertise = expertise; }
    public int getHoursVolunteered() { return hoursVolunteered; }
    public void setHoursVolunteered(int hours) { this.hoursVolunteered = hours; }
    
    // Add volunteer hours to the contributor's total
    public void addVolunteerHours(int hours) { this.hoursVolunteered += hours; }

    /*
      Calculate influence score for individual contributors based on:
      - Number of associated projects (80% weight)
      - Total hours volunteered (1% weight per hour)
     */
    @Override
    public double calculateInfluenceScore() {
        return getAssociatedProjects().size() * 0.8 + hoursVolunteered * 0.01;
    }
}


