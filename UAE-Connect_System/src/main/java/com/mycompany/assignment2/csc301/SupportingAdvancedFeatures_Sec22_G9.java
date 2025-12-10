/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.List;

// Partnership Suggestion
class PartnershipSuggestion {
    private final Contributor_Sec22_G9 contributor1;
    private final Contributor_Sec22_G9 contributor2;
    private final double overallScore;
    private final double compatibility;
    private final double networkProximity;
    private final double strategicValue;
    
    public PartnershipSuggestion(Contributor_Sec22_G9 contributor1, Contributor_Sec22_G9 contributor2, 
                                double overallScore, double compatibility, 
                                double networkProximity, double strategicValue) {
        this.contributor1 = contributor1;
        this.contributor2 = contributor2;
        this.overallScore = overallScore;
        this.compatibility = compatibility;
        this.networkProximity = networkProximity;
        this.strategicValue = strategicValue;
    }
    
    public Contributor_Sec22_G9 getContributor1() { return contributor1; }
    public Contributor_Sec22_G9 getContributor2() { return contributor2; }
    public double getOverallScore() { return overallScore; }
    public double getCompatibility() { return compatibility; }
    public double getNetworkProximity() { return networkProximity; }
    public double getStrategicValue() { return strategicValue; }
    
    @Override
    public String toString() {
        return String.format("Partnership: %s ↔ %s | Score: %.2f | Compatibility: %.2f | Proximity: %.2f",
                contributor1.getName(), contributor2.getName(), overallScore, compatibility, networkProximity);
    }
}

// Collaboration Strength
class CollaborationStrength {
    private final Collaboration_Sec22_G9 collaboration;
    private final double strength;
    
    public CollaborationStrength(Collaboration_Sec22_G9 collaboration, double strength) {
        this.collaboration = collaboration;
        this.strength = strength;
    }
    
    public Collaboration_Sec22_G9 getCollaboration() { return collaboration; }
    public double getStrength() { return strength; }
}

// Region Data for Regional Impact Analysis
class RegionData {
    private final String region;
    private final int contributorCount;
    private final int collaborationCount;
    private final int projectCount;
    private final double engagementScore;
    
    public RegionData(String region, int contributorCount, int collaborationCount, 
                     int projectCount, double engagementScore) {
        this.region = region;
        this.contributorCount = contributorCount;
        this.collaborationCount = collaborationCount;
        this.projectCount = projectCount;
        this.engagementScore = engagementScore;
    }
    
    public String getRegion() { return region; }
    public int getContributorCount() { return contributorCount; }
    public int getCollaborationCount() { return collaborationCount; }
    public int getProjectCount() { return projectCount; }
    public double getEngagementScore() { return engagementScore; }
}

// Regional Impact
class RegionalImpact {
    private final List<RegionData> regionDataList;
    
    public RegionalImpact(List<RegionData> regionDataList) {
        this.regionDataList = regionDataList;
    }
    
    public List<RegionData> getRegionDataList() { return regionDataList; }
    
    public void printReport() {
        System.out.println("=== Regional Impact Analysis ===");
        for (RegionData region : regionDataList) {
            System.out.printf("Region: %s | Engagement: %.2f | Contributors: %d | Collaborations: %d | Projects: %d%n",
                    region.getRegion(), region.getEngagementScore(), 
                    region.getContributorCount(), region.getCollaborationCount(), region.getProjectCount());
        }
    }
}