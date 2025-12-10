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
  Analyzes collaboration networks to extract insights about contributor relationships,
  community structures, and network properties. Provides methods for calculating
  engagement rankings, detecting communities, finding paths, and identifying key
  influencers within the collaboration network.
 */
public class CollaborationAnalyzer_Sec22_G9 {
    private final Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network;

    // Constructor initializes with a collaboration network graph
    public CollaborationAnalyzer_Sec22_G9(Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network) {
        this.network = network;
    }

    // Calculate engagement rankings based on degree centrality (number of connections)
    public List<Contributor_Sec22_G9> calculateEngagementRankings() {
        List<Contributor_Sec22_G9> contributors = new ArrayList<>(network.vertexSet());
        
        // Sort by degree centrality (number of connections) using bubble sort
        for (int i = 0; i < contributors.size() - 1; i++) {
            for (int j = 0; j < contributors.size() - i - 1; j++) {
                int degree1 = network.degreeOf(contributors.get(j));
                int degree2 = network.degreeOf(contributors.get(j + 1));
                if (degree1 < degree2) {
                    Contributor_Sec22_G9 temp = contributors.get(j);
                    contributors.set(j, contributors.get(j + 1));
                    contributors.set(j + 1, temp);
                }
            }
        }
        return contributors;
    }

    // Detect communities in the network using connected components
    public List<Set<Contributor_Sec22_G9>> detectCommunities() {
        List<Set<Contributor_Sec22_G9>> communities = new ArrayList<>();
        Set<Contributor_Sec22_G9> visited = new HashSet<>();
        
        // Find all connected components as communities
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (!visited.contains(contributor)) {
                Set<Contributor_Sec22_G9> community = new HashSet<>();
                bfsCommunityDetection(contributor, community, visited);
                communities.add(community);
            }
        }
        return communities;
    }

    // BFS algorithm for community detection
    private void bfsCommunityDetection(Contributor_Sec22_G9 start, Set<Contributor_Sec22_G9> community, Set<Contributor_Sec22_G9> visited) {
        Queue<Contributor_Sec22_G9> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            Contributor_Sec22_G9 current = queue.poll();
            community.add(current);
            
            // Explore all neighbors through collaboration edges
            for (Collaboration_Sec22_G9 edge : network.edgesOf(current)) {
                Contributor_Sec22_G9 neighbor = network.getEdgeSource(edge).equals(current) ? 
                    network.getEdgeTarget(edge) : network.getEdgeSource(edge);
                
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    // Find shortest path between two contributors using BFS
    public List<Contributor_Sec22_G9> findShortestPath(String startId, String endId) throws UAEConnectException {
        Contributor_Sec22_G9 start = findContributorById(startId);
        Contributor_Sec22_G9 end = findContributorById(endId);
        
        if (start == null || end == null)
            throw new ContributorNotFoundException(startId);
        
        // Using BFS for shortest path in unweighted graph
        List<Contributor_Sec22_G9> path = new ArrayList<>();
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
        
        return new ArrayList<>(); // No path found
    }

    // Reconstruct path from parent map after BFS traversal
    private List<Contributor_Sec22_G9> reconstructPath(Map<Contributor_Sec22_G9, Contributor_Sec22_G9> parentMap, Contributor_Sec22_G9 end) {
        List<Contributor_Sec22_G9> path = new ArrayList<>();
        Contributor_Sec22_G9 current = end;
        
        // Backtrack from end to start using parent pointers
        while (current != null) {
            path.add(0, current);
            current = parentMap.get(current);
        }
        
        return path;
    }

    // Check if the entire network is connected (single community)
    public boolean isNetworkConnected() {
        return detectCommunities().size() == 1;
    }

    // Find top influencers based on combined metrics
    public List<Contributor_Sec22_G9> findKeyInfluencers() {
        List<Contributor_Sec22_G9> influencers = new ArrayList<>(network.vertexSet());
        
        // Sort by influence score using bubble sort
        for (int i = 0; i < influencers.size() - 1; i++) {
            for (int j = 0; j < influencers.size() - i - 1; j++) {
                double score1 = calculateInfluenceScore(influencers.get(j));
                double score2 = calculateInfluenceScore(influencers.get(j + 1));
                if (score1 < score2) {
                    Contributor_Sec22_G9 temp = influencers.get(j);
                    influencers.set(j, influencers.get(j + 1));
                    influencers.set(j + 1, temp);
                }
            }
        }
        
        // Return top 10 influencers or all if less than 10
        return influencers.subList(0, Math.min(10, influencers.size()));
    }

    // Calculate influence score combining degree and betweenness centrality
    private double calculateInfluenceScore(Contributor_Sec22_G9 contributor) {
        int degree = network.degreeOf(contributor);
        double betweenness = calculateBetweennessCentrality(contributor);
        return degree * 0.6 + betweenness * 0.4; // Weighted combination
    }

    // Calculate betweenness centrality for a node
    private double calculateBetweennessCentrality(Contributor_Sec22_G9 node) {
        int shortestPathsThrough = 0;
        int totalShortestPaths = 0;
        
        List<Contributor_Sec22_G9> vertices = new ArrayList<>(network.vertexSet());
        
        // Count how many shortest paths pass through this node
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = i + 1; j < vertices.size(); j++) {
                if (!vertices.get(i).equals(node) && !vertices.get(j).equals(node)) {
                    try {
                        List<Contributor_Sec22_G9> path = findShortestPath(vertices.get(i).getId(), vertices.get(j).getId());
                        if (!path.isEmpty()) {
                            totalShortestPaths++;
                            if (path.contains(node)) {
                                shortestPathsThrough++;
                            }
                        }
                    } catch (UAEConnectException e) {
                        // Skip if no path exists
                    }
                }
            }
        }
        
        return totalShortestPaths == 0 ? 0 : (double) shortestPathsThrough / totalShortestPaths;
    }

    // Find contributor by ID in the network
    private Contributor_Sec22_G9 findContributorById(String id) {
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.getId().equals(id)) {
                return contributor;
            }
        }
        return null;
    }

    // Find bridge contributors that connect different communities
    public List<Contributor_Sec22_G9> findBridgeContributors() {
        List<Contributor_Sec22_G9> bridgeContributors = new ArrayList<>();
        
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (isBridgeContributor(contributor)) {
                bridgeContributors.add(contributor);
            }
        }
        
        return bridgeContributors;
    }

    // Check if a contributor acts as a bridge between communities
    private boolean isBridgeContributor(Contributor_Sec22_G9 contributor) {
        // A bridge contributor connects different communities
        int initialCommunities = detectCommunities().size();
        
        // Temporarily remove the contributor to test connectivity
        Set<Collaboration_Sec22_G9> edgesToRemove = new HashSet<>(network.edgesOf(contributor));
        network.removeAllEdges(edgesToRemove);
        network.removeVertex(contributor);
        
        int finalCommunities = detectCommunities().size();
        
        // Restore the contributor and edges
        network.addVertex(contributor);
        for (Collaboration_Sec22_G9 edge : edgesToRemove) {
            network.addEdge(network.getEdgeSource(edge), network.getEdgeTarget(edge), edge);
        }
        
        // If removing increases communities, it was a bridge
        return finalCommunities > initialCommunities;
    }
}
