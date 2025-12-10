/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import org.jgrapht.Graph;
import java.util.*;

/*
  The AdvancedFeatures_Sec22_G9 class provides advanced analytical and predictive
  functionalities for the UAE Community Engagement Network. 
  It builds on the graph structure of contributors and collaborations to:
  1. Analyze collaboration strengths.
  2. Suggest potential partnerships.
  3. Assess regional impact.
  4. Identify critical contributors (nodes) affecting network resilience.
  This class integrates data from both the network (graph) and projects list 
  to derive insights, rankings, and recommendations for community engagement analysis.
 */
public class AdvancedFeatures_Sec22_G9 {
    private final Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network;
    private final List<CommunityProject_Sec22_G9> projects;

    // Constructor initializing network and project data
    public AdvancedFeatures_Sec22_G9(Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network, List<CommunityProject_Sec22_G9> projects) {
        this.network = network;
        this.projects = projects;
    }

    // Calculates collaboration strength for all collaborations and sorts them by strength
    public List<CollaborationStrength> analyzeCollaborationStrength() {
        List<CollaborationStrength> strengths = new ArrayList<>();
        
        // Calculate and store strength for each collaboration
        for (Collaboration_Sec22_G9 collaboration : network.edgeSet()) {
            double strength = collaboration.calculateStrength();
            collaboration.setStrength(strength);
            strengths.add(new CollaborationStrength(collaboration, strength));
        }
        
        // Bubble sort based on strength (descending)
        for (int i = 0; i < strengths.size() - 1; i++) {
            for (int j = 0; j < strengths.size() - i - 1; j++) {
                if (strengths.get(j).getStrength() < strengths.get(j + 1).getStrength()) {
                    CollaborationStrength temp = strengths.get(j);
                    strengths.set(j, strengths.get(j + 1));
                    strengths.set(j + 1, temp);
                }
            }
        }
        
        return strengths;
    }

    // Retrieves top N strongest collaborations
    public List<Collaboration_Sec22_G9> getStrongestCollaborations(int limit) {
        List<CollaborationStrength> strengths = analyzeCollaborationStrength();
        List<Collaboration_Sec22_G9> result = new ArrayList<>();
        
        // Add strongest collaborations based on limit
        for (int i = 0; i < Math.min(limit, strengths.size()); i++) {
            result.add(strengths.get(i).getCollaboration());
        }
        
        return result;
    }

    // Retrieves weakest N collaborations
    public List<Collaboration_Sec22_G9> getWeakestCollaborations(int limit) {
        List<CollaborationStrength> strengths = analyzeCollaborationStrength();
        List<Collaboration_Sec22_G9> result = new ArrayList<>();
        
        // Start from weakest end of list
        for (int i = strengths.size() - 1; i >= Math.max(0, strengths.size() - limit); i--) {
            result.add(strengths.get(i).getCollaboration());
        }
        
        return result;
    }

    // Suggests partnerships for a specific contributor based on compatibility and network factors
    public List<PartnershipSuggestion> suggestPotentialPartnerships(String contributorId) throws UAEConnectException {
        Contributor_Sec22_G9 target = findContributorById(contributorId);
        if (target == null) {
            throw new ContributorNotFoundException(contributorId);
        }
        
        List<PartnershipSuggestion> suggestions = new ArrayList<>();
        
        // Evaluate all potential partners who are not directly connected
        for (Contributor_Sec22_G9 potentialPartner : network.vertexSet()) {
            if (!potentialPartner.getId().equals(contributorId) && 
                !areDirectlyConnected(target, potentialPartner)) {
                
                // Calculate various metrics for compatibility
                double compatibility = target.calculateCompatibility(potentialPartner);
                double networkProximity = calculateNetworkProximity(target, potentialPartner);
                double strategicValue = calculateStrategicValue(target, potentialPartner);
                
                // Weighted overall score
                double overallScore = compatibility * 0.4 + networkProximity * 0.3 + strategicValue * 0.3;
                
                // Accept only highly compatible suggestions
                if (overallScore > 0.45) {
                    suggestions.add(new PartnershipSuggestion(
                        target, potentialPartner, overallScore, compatibility, 
                        networkProximity, strategicValue
                    ));
                }
            }
        }
        
        // Sort by overall score (descending)
        for (int i = 0; i < suggestions.size() - 1; i++) {
            for (int j = 0; j < suggestions.size() - i - 1; j++) {
                if (suggestions.get(j).getOverallScore() < suggestions.get(j + 1).getOverallScore()) {
                    PartnershipSuggestion temp = suggestions.get(j);
                    suggestions.set(j, suggestions.get(j + 1));
                    suggestions.set(j + 1, temp);
                }
            }
        }
        
        return suggestions.subList(0, Math.min(10, suggestions.size()));
    }

    // Suggests partnerships based on shared interests
    public List<PartnershipSuggestion> suggestPartnershipsByInterest(String interest) {
        List<PartnershipSuggestion> suggestions = new ArrayList<>();
        List<Contributor_Sec22_G9> interestedContributors = new ArrayList<>();
        
        // Find all contributors with the given interest
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.hasInterest(interest)) {
                interestedContributors.add(contributor);
            }
        }
        
        // Evaluate pairwise potential partnerships
        for (int i = 0; i < interestedContributors.size(); i++) {
            for (int j = i + 1; j < interestedContributors.size(); j++) {
                Contributor_Sec22_G9 c1 = interestedContributors.get(i);
                Contributor_Sec22_G9 c2 = interestedContributors.get(j);
                
                if (!areDirectlyConnected(c1, c2)) {
                    double compatibility = c1.calculateCompatibility(c2);
                    double networkProximity = calculateNetworkProximity(c1, c2);
                    
                    double overallScore = compatibility * 0.7 + networkProximity * 0.3;
                    
                    if (overallScore > 0.5) {
                        suggestions.add(new PartnershipSuggestion(
                            c1, c2, overallScore, compatibility, networkProximity, 0.5
                        ));
                    }
                }
            }
        }
        
        // Sort suggestions by score
        for (int i = 0; i < suggestions.size() - 1; i++) {
            for (int j = 0; j < suggestions.size() - i - 1; j++) {
                if (suggestions.get(j).getOverallScore() < suggestions.get(j + 1).getOverallScore()) {
                    PartnershipSuggestion temp = suggestions.get(j);
                    suggestions.set(j, suggestions.get(j + 1));
                    suggestions.set(j + 1, temp);
                }
            }
        }
        
        return suggestions;
    }

    // Checks if two contributors share a direct connection
    private boolean areDirectlyConnected(Contributor_Sec22_G9 c1, Contributor_Sec22_G9 c2) {
        return network.getAllEdges(c1, c2).size() > 0;
    }

    // Calculates closeness in the network based on path length
    private double calculateNetworkProximity(Contributor_Sec22_G9 c1, Contributor_Sec22_G9 c2) {
        List<Contributor_Sec22_G9> path = findShortestPath(c1, c2);
        if (path.isEmpty()) return 0.0;
        return 1.0 / path.size();
    }

    // Calculates strategic value based on type and regional compatibility
    private double calculateStrategicValue(Contributor_Sec22_G9 c1, Contributor_Sec22_G9 c2) {
        double typeValue = c1.calculateTypeCompatibility(c2);
        double regionValue = c1.getRegion().equals(c2.getRegion()) ? 0.7 : 1.0;
        return (typeValue + regionValue) / 2.0;
    }

    // Breadth-First Search (BFS) to find shortest connection path between two contributors
    private List<Contributor_Sec22_G9> findShortestPath(Contributor_Sec22_G9 start, Contributor_Sec22_G9 end) {
        Map<Contributor_Sec22_G9, Contributor_Sec22_G9> parentMap = new HashMap<>();
        Queue<Contributor_Sec22_G9> queue = new LinkedList<>();
        Set<Contributor_Sec22_G9> visited = new HashSet<>();
        
        queue.add(start);
        visited.add(start);
        parentMap.put(start, null);
        
        while (!queue.isEmpty()) {
            Contributor_Sec22_G9 current = queue.poll();
            
            if (current.equals(end)) {
                return reconstructPath(parentMap, end);
            }
            
            // Traverse neighbors
            for (Collaboration_Sec22_G9 edge : network.edgesOf(current)) {
                Contributor_Sec22_G9 neighbor = network.getEdgeSource(edge).equals(current) ? 
                    network.getEdgeTarget(edge) : network.getEdgeSource(edge);
                
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        
        return new ArrayList<>();
    }

    // Reconstructs shortest path from parent map
    private List<Contributor_Sec22_G9> reconstructPath(Map<Contributor_Sec22_G9, Contributor_Sec22_G9> parentMap, Contributor_Sec22_G9 end) {
        List<Contributor_Sec22_G9> path = new ArrayList<>();
        Contributor_Sec22_G9 current = end;
        
        while (current != null) {
            path.add(0, current);
            current = parentMap.get(current);
        }
        
        return path;
    }

    // Analyzes engagement and collaboration impact per region
    public RegionalImpact analyzeRegionalImpact() {
        List<RegionData> regionDataList = new ArrayList<>();
        Set<String> regions = new HashSet<>();
        
        // Gather all unique regions from contributors and projects
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            regions.add(contributor.getRegion());
        }
        for (CommunityProject_Sec22_G9 project : projects) {
            regions.add(project.getRegion());
        }
        
        // Compute engagement metrics per region
        for (String region : regions) {
            int contributorCount = 0;
            int collaborationCount = 0;
            int projectCount = 0;
            
            // Count contributors in region
            for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
                if (contributor.getRegion().equals(region)) {
                    contributorCount++;
                }
            }
            
            // Count collaborations within same region
            for (Collaboration_Sec22_G9 collaboration : network.edgeSet()) {
                Contributor_Sec22_G9 source = network.getEdgeSource(collaboration);
                Contributor_Sec22_G9 target = network.getEdgeTarget(collaboration);
                if (source.getRegion().equals(region) && target.getRegion().equals(region)) {
                    collaborationCount++;
                }
            }
            
            // Count regional projects
            for (CommunityProject_Sec22_G9 project : projects) {
                if (project.getRegion().equals(region)) {
                    projectCount++;
                }
            }
            
            // Weighted engagement score formula
            double engagementScore = contributorCount * 0.3 + collaborationCount * 0.4 + projectCount * 0.3;
            regionDataList.add(new RegionData(region, contributorCount, collaborationCount, projectCount, engagementScore));
        }
        
        // Sort regions by engagement score
        for (int i = 0; i < regionDataList.size() - 1; i++) {
            for (int j = 0; j < regionDataList.size() - i - 1; j++) {
                if (regionDataList.get(j).getEngagementScore() < regionDataList.get(j + 1).getEngagementScore()) {
                    RegionData temp = regionDataList.get(j);
                    regionDataList.set(j, regionDataList.get(j + 1));
                    regionDataList.set(j + 1, temp);
                }
            }
        }
        
        return new RegionalImpact(regionDataList);
    }

    // Identifies the most engaged (top-performing) region
    public String identifyMostEngagedRegion() {
        RegionalImpact impact = analyzeRegionalImpact();
        List<RegionData> regions = impact.getRegionDataList();
        return regions.isEmpty() ? "No data" : regions.get(0).getRegion();
    }

    // Identifies under-serviced regions based on engagement threshold
    public List<String> identifyUnderServicedRegions(double threshold) {
        RegionalImpact impact = analyzeRegionalImpact();
        List<RegionData> regions = impact.getRegionDataList();
        List<String> underServiced = new ArrayList<>();
        
        if (regions.isEmpty()) return underServiced;
        
        double maxEngagement = regions.get(0).getEngagementScore();
        
        // Compare each region’s engagement to threshold
        for (RegionData region : regions) {
            if (region.getEngagementScore() / maxEngagement < threshold) {
                underServiced.add(region.getRegion());
            }
        }
        
        return underServiced;
    }

    private Contributor_Sec22_G9 findContributorById(String id) {
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.getId().equals(id)) {
                return contributor;
            }
        }
        return null;
    }
}
