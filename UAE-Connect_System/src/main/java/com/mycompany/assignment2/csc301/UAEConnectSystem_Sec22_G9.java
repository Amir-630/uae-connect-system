/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultUndirectedGraph;
import java.util.*;

/*
  The UAEConnectSystem_Sec22_G9 class represents the core management system 
  for the UAE Community Engagement Network. It maintains contributors, 
  collaborations, and community projects, and provides advanced analysis and 
  visualization features for understanding the social network’s structure and impact.
 */
public class UAEConnectSystem_Sec22_G9 {

    // Core components of the network system
    private final Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network;
    private final List<CommunityProject_Sec22_G9> projects;
    private final ContributorManager_Sec22_G9 contributorManager;
    private final CollaborationAnalyzer_Sec22_G9 analyzer;
    private final NetworkVisualizer_Sec22_G9 visualizer;
    private final AdvancedFeatures_Sec22_G9 advancedFeatures;
    
    // Initializes the system and its main components
    public UAEConnectSystem_Sec22_G9() {
        this.network = new DefaultUndirectedGraph<>(Collaboration_Sec22_G9.class);
        this.projects = new ArrayList<>();
        this.contributorManager = new ContributorManager_Sec22_G9(network);
        this.analyzer = new CollaborationAnalyzer_Sec22_G9(network);
        this.visualizer = new NetworkVisualizer_Sec22_G9(network);
        this.advancedFeatures = new AdvancedFeatures_Sec22_G9(network, projects);
    }
    
    // === Basic Operations ===
    public void addContributor(Contributor_Sec22_G9 contributor) throws UAEConnectException {
        contributorManager.addContributor(contributor);
    }
    
    public void createCollaboration(String contributor1Id, String contributor2Id, 
                                   String projectId, CollaborationType type) throws UAEConnectException {
        contributorManager.createCollaboration(contributor1Id, contributor2Id, projectId, type);
    }
    
    public void updateContributor(String contributorId, String newName, String newRegion) throws UAEConnectException {
        contributorManager.updateContributor(contributorId, newName, newRegion);
    }
    
    public void removeContributor(String contributorId) throws UAEConnectException {
        contributorManager.removeContributor(contributorId);
    }
    
    public void removeCollaboration(String contributor1Id, String contributor2Id, String projectId) throws UAEConnectException {
        contributorManager.removeCollaboration(contributor1Id, contributor2Id, projectId);
    }
    
    // === Analysis Operations ===
    // Provides engagement-based rankings of contributors
    public List<Contributor_Sec22_G9> getEngagementRankings() {
        return analyzer.calculateEngagementRankings();
    }
    
    // Detects clusters or communities within the network
    public List<Set<Contributor_Sec22_G9>> detectCommunities() {
        return analyzer.detectCommunities();
    }
    
    // Finds the shortest path between two contributors
    public List<Contributor_Sec22_G9> findShortestPath(String startId, String endId) throws UAEConnectException {
        return analyzer.findShortestPath(startId, endId);
    }
    
    public boolean isNetworkConnected() {
        return analyzer.isNetworkConnected();
    }
    
    public List<Contributor_Sec22_G9> findKeyInfluencers() {
        return analyzer.findKeyInfluencers();
    }
    
    public List<Contributor_Sec22_G9> findBridgeContributors() {
        return analyzer.findBridgeContributors();
    }
    
    // === Project Management ===
    public void addProject(CommunityProject_Sec22_G9 project) {
        if (!projects.contains(project)) {
            projects.add(project);
        }
    }
    
    // Retrieves projects that belong to a specific region
    public List<CommunityProject_Sec22_G9> getProjectsByRegion(String region) {
        List<CommunityProject_Sec22_G9> result = new ArrayList<>();
        for (CommunityProject_Sec22_G9 project : projects) {
            if (project.getRegion().equals(region)) {
                result.add(project);
            }
        }
        return result;
    }
    
    // Retrieves projects that match a given category
    public List<CommunityProject_Sec22_G9> getProjectsByCategory(ProjectCategory category) {
        List<CommunityProject_Sec22_G9> result = new ArrayList<>();
        for (CommunityProject_Sec22_G9 project : projects) {
            if (project.getCategory() == category) {
                result.add(project);
            }
        }
        return result;
    }
    
    // === Advanced Features ===
    public List<CollaborationStrength> analyzeCollaborationStrength() {
        return advancedFeatures.analyzeCollaborationStrength();
    }
    
    public List<Collaboration_Sec22_G9> getStrongestCollaborations(int limit) {
        return advancedFeatures.getStrongestCollaborations(limit);
    }
    
    public List<Collaboration_Sec22_G9> getWeakestCollaborations(int limit) {
        return advancedFeatures.getWeakestCollaborations(limit);
    }
    
    public List<PartnershipSuggestion> suggestPotentialPartnerships(String contributorId) throws UAEConnectException {
        return advancedFeatures.suggestPotentialPartnerships(contributorId);
    }
    
    public List<PartnershipSuggestion> suggestPartnershipsByInterest(String interest) {
        return advancedFeatures.suggestPartnershipsByInterest(interest);
    }
    
    public RegionalImpact analyzeRegionalImpact() {
        return advancedFeatures.analyzeRegionalImpact();
    }
    
    public String identifyMostEngagedRegion() {
        return advancedFeatures.identifyMostEngagedRegion();
    }
    
    public List<String> identifyUnderServicedRegions(double threshold) {
        return advancedFeatures.identifyUnderServicedRegions(threshold);
    }
    
    // === Additional Utility Operations ===
    public void addInterestToContributor(String contributorId, String interest) throws UAEConnectException {
        Contributor_Sec22_G9 contributor = contributorManager.findContributorById(contributorId);
        if (contributor == null) {
            throw new ContributorNotFoundException(contributorId);
        }
        contributor.addInterest(interest);
    }
    
    // Records an interaction between two contributors in a collaboration
    public void recordCollaborationInteraction(String contributor1Id, String contributor2Id, String projectId) throws UAEConnectException {
        Collaboration_Sec22_G9 collaboration = contributorManager.findCollaboration(contributor1Id, contributor2Id, projectId);
        if (collaboration != null) {
            collaboration.incrementInteraction();
        } else {
            throw new InvalidOperationException("Collaboration not found between " + contributor1Id + " and " + contributor2Id + " for project " + projectId);
        }
    }
    
    public Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> getNetwork() {
        return this.network;
    }
    
    // === Data Access ===
    public List<Contributor_Sec22_G9> getAllContributors() {
        return new ArrayList<>(network.vertexSet());
    }
    
    public List<Collaboration_Sec22_G9> getAllCollaborations() {
        return new ArrayList<>(network.edgeSet());
    }
    
    public List<CommunityProject_Sec22_G9> getAllProjects() {
        return new ArrayList<>(projects);
    }
    
    public Contributor_Sec22_G9 getContributorById(String id) {
        return contributorManager.findContributorById(id);
    }
    
    // === Visualization ===
    public void displayNetwork() {
        visualizer.displayNetwork();
    }
    
    public void displayCommunityStructure() {
        visualizer.displayCommunityStructure(detectCommunities());
    }
    
    public void displayEngagementRankings() {
        visualizer.displayEngagementRankings(getEngagementRankings());
    }
    
    // === File Operations ===
    public void loadFromFile(String filename) throws UAEConnectException {
        FileDataLoader_Sec22_G9.loadData(this, filename);
    }
    
    public void saveToFile(String filename) throws UAEConnectException {
        FileDataSaver_Sec22_G9.saveData(this, filename);
    }
}

