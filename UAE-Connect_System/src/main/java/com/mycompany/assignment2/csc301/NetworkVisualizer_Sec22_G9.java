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
  The NetworkVisualizer_Sec22_G9 class is responsible for displaying information 
  about a social or collaborative network of contributors within the UAE Community 
  Engagement Network. It uses a graph structure where nodes represent contributors 
  and edges represent collaborations between them. The class provides methods to:
   - Display the entire network and details of each contributor.
   - Show identified community structures within the network.
   - Display contributors ranked by their level of engagement (connections).
 */

public class NetworkVisualizer_Sec22_G9 {

    // The graph that stores contributors (vertices) and their collaborations (edges)
    private final Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network;
    
    // Constructor initializes the visualizer with a given network graph
    public NetworkVisualizer_Sec22_G9(Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network) {
        this.network = network;
    }
    
    /*
      Displays the overall structure of the network, including:
      - Total contributors and collaborations
      - Details of each contributor and their connections
     */
    public void displayNetwork() {
        System.out.println("=== UAE Community Engagement Network ===");
        System.out.println("Total Contributors: " + network.vertexSet().size());
        System.out.println("Total Collaborations: " + network.edgeSet().size());
        System.out.println();
        
        // Loop through all contributors (vertices) in the network
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            System.out.println("Contributor: " + contributor.getName() + " (" + contributor.getType() + ")");
            System.out.println("  Region: " + contributor.getRegion());
            System.out.println("  Connections: " + network.degreeOf(contributor)); // Degree = number of connections
            System.out.println("  Projects: " + contributor.getAssociatedProjects().size());
            
            // Create a list to store all connected contributors
            List<Contributor_Sec22_G9> connections = new ArrayList<>();
            
            // Loop through all edges connected to this contributor
            for (Collaboration_Sec22_G9 edge : network.edgesOf(contributor)) {
                // Determine the other end (neighbor) of the edge
                Contributor_Sec22_G9 neighbor = network.getEdgeSource(edge).equals(contributor) ? 
                    network.getEdgeTarget(edge) : network.getEdgeSource(edge);
                connections.add(neighbor);
            }
            
            // Print all connected contributors (or "None" if isolated)
            System.out.println("  Connected to: " + connections.stream()
                    .map(Contributor_Sec22_G9::getName)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("None"));
            System.out.println("---");
        }
    }
    
    /*
      Displays the detected community structures in the network.
      Each community is shown with its number of members and their details.
     */
    public void displayCommunityStructure(List<Set<Contributor_Sec22_G9>> communities) {
        System.out.println("=== Community Structure ===");
        System.out.println("Number of Communities: " + communities.size());
        
        // Loop through each community and display its members
        for (int i = 0; i < communities.size(); i++) {
            System.out.println("Community " + (i + 1) + ": " + communities.get(i).size() + " members");
            for (Contributor_Sec22_G9 member : communities.get(i)) {
                System.out.println("  - " + member.getName() + " (" + member.getType() + ")");
            }
        }
    }
    
    /*
      Displays contributors ranked by their engagement level in the network.
      Engagement is typically measured by the number of connections.
     */
    public void displayEngagementRankings(List<Contributor_Sec22_G9> rankings) {
        System.out.println("=== Engagement Rankings ===");
        // Iterate through the ranked list and print each contributor with their connection count
        for (int i = 0; i < rankings.size(); i++) {
            Contributor_Sec22_G9 contributor = rankings.get(i);
            System.out.printf("%d. %s - %d connections%n", 
                i + 1, contributor.getName(), network.degreeOf(contributor));
        }
    }
}

