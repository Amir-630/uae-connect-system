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
  Manages contributor operations and collaborations within the network graph.
  Provides methods for adding/removing contributors, creating collaborations,
  and querying contributor information. Handles all graph operations and
  maintains data consistency across the collaboration network.
 */
public class ContributorManager_Sec22_G9 {
    private final Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network;

    // Constructor initializes with the collaboration network graph
    public ContributorManager_Sec22_G9(Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network) {
        this.network = network;
    }

    // Add a new contributor to the network if they don't already exist
    public void addContributor(Contributor_Sec22_G9 contributor) throws UAEConnectException {
        if (findContributorById(contributor.getId()) != null) {
            throw new InvalidOperationException("Contributor with ID " + contributor.getId() + " already exists");
        }
        network.addVertex(contributor);
    }

    // Create a new collaboration between two contributors for a specific project
    public void createCollaboration(String contributor1Id, String contributor2Id, 
                                   String projectId, CollaborationType type) throws UAEConnectException {
        Contributor_Sec22_G9 c1 = findContributorById(contributor1Id);
        Contributor_Sec22_G9 c2 = findContributorById(contributor2Id);
        
        // Validate both contributors exist
        if (c1 == null) {
            throw new ContributorNotFoundException(contributor1Id);
        }
        if (c2 == null) {
            throw new ContributorNotFoundException(contributor2Id);
        }
        
        // Check if collaboration already exists
        if (hasCollaboration(c1, c2, projectId)) {
            throw new CollaborationExistsException(contributor1Id, contributor2Id, projectId);
        }
        
        // Create and add new collaboration to the network
        String collaborationId = generateCollaborationId(contributor1Id, contributor2Id, projectId);
        Collaboration_Sec22_G9 collaboration = new Collaboration_Sec22_G9(projectId, collaborationId, type);
        network.addEdge(c1, c2, collaboration);
        
        // Update contributors' associated projects
        c1.getAssociatedProjects().add(projectId);
        c2.getAssociatedProjects().add(projectId);
    }

    // Update contributor profile information
    public void updateContributor(String contributorId, String newName, String newRegion) throws UAEConnectException {
        Contributor_Sec22_G9 contributor = findContributorById(contributorId);
        if (contributor == null) {
            throw new ContributorNotFoundException(contributorId);
        }
        
        contributor.setName(newName);
        contributor.setRegion(newRegion);
    }

    // Remove a contributor and all their collaborations from the network
    public void removeContributor(String contributorId) throws UAEConnectException {
        Contributor_Sec22_G9 contributor = findContributorById(contributorId);
        if (contributor == null) {
            throw new ContributorNotFoundException(contributorId);
        }
        
        // Remove all edges connected to this contributor
        List<Collaboration_Sec22_G9> edgesToRemove = new ArrayList<>(network.edgesOf(contributor));
        network.removeAllEdges(edgesToRemove);
        
        // Remove the vertex
        network.removeVertex(contributor);
    }

    // Remove a specific collaboration between two contributors for a project
    public void removeCollaboration(String contributor1Id, String contributor2Id, String projectId) throws UAEConnectException {
        Contributor_Sec22_G9 c1 = findContributorById(contributor1Id);
        Contributor_Sec22_G9 c2 = findContributorById(contributor2Id);
        
        if (c1 == null || c2 == null) {
            throw new ContributorNotFoundException(c1 == null ? contributor1Id : contributor2Id);
        }
        
        // Find the specific collaboration to remove
        Collaboration_Sec22_G9 collaborationToRemove = null;
        for (Collaboration_Sec22_G9 collaboration : network.getAllEdges(c1, c2)) {
            if (collaboration.getProjectId().equals(projectId)) {
                collaborationToRemove = collaboration;
                break;
            }
        }
        
        if (collaborationToRemove != null) {
            network.removeEdge(collaborationToRemove);
            
            // Update contributors' associated projects
            c1.getAssociatedProjects().remove(projectId);
            c2.getAssociatedProjects().remove(projectId);
        } else {
            throw new InvalidOperationException("Collaboration not found between " + contributor1Id + " and " + contributor2Id + " for project " + projectId);
        }
    }

    // Find a specific collaboration between two contributors for a project
    public Collaboration_Sec22_G9 findCollaboration(String contributor1Id, String contributor2Id, String projectId) {
        Contributor_Sec22_G9 c1 = findContributorById(contributor1Id);
        Contributor_Sec22_G9 c2 = findContributorById(contributor2Id);
        
        if (c1 == null || c2 == null) return null;
        
        // Search through all edges between the two contributors
        for (Collaboration_Sec22_G9 collaboration : network.getAllEdges(c1, c2)) {
            if (collaboration.getProjectId().equals(projectId)) {
                return collaboration;
            }
        }
        return null;
    }

    // Find contributor by their unique ID
    public Contributor_Sec22_G9 findContributorById(String id) {
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.getId().equals(id)) {
                return contributor;
            }
        }
        return null;
    }

    // Find all contributors in a specific region
    public List<Contributor_Sec22_G9> findContributorsByRegion(String region) {
        List<Contributor_Sec22_G9> result = new ArrayList<>();
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.getRegion().equalsIgnoreCase(region)) {
                result.add(contributor);
            }
        }
        return result;
    }

    // Find all contributors of a specific type
    public List<Contributor_Sec22_G9> findContributorsByType(ContributorType type) {
        List<Contributor_Sec22_G9> result = new ArrayList<>();
        for (Contributor_Sec22_G9 contributor : network.vertexSet()) {
            if (contributor.getType() == type) {
                result.add(contributor);
            }
        }
        return result;
    }

    // Check if a collaboration already exists between two contributors for a project
    private boolean hasCollaboration(Contributor_Sec22_G9 c1, Contributor_Sec22_G9 c2, String projectId) {
        for (Collaboration_Sec22_G9 collaboration : network.getAllEdges(c1, c2)) {
            if (collaboration.getProjectId().equals(projectId)) {
                return true;
            }
        }
        return false;
    }

    // Generate a unique collaboration ID by sorting contributor IDs to ensure consistency
    private String generateCollaborationId(String c1Id, String c2Id, String projectId) {
        // Ensure consistent ordering to avoid duplicates (A_B vs B_A)
        String[] ids = {c1Id, c2Id};
        Arrays.sort(ids);
        return ids[0] + "_" + ids[1] + "_" + projectId;
    }
}
