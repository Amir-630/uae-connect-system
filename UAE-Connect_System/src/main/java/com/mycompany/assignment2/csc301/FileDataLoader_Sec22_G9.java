/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.io.*;

/*
  The FileDataLoader_Sec22_G9 class handles reading and loading system data 
  (contributors, collaborations, projects, interests) from a text file into 
  the UAEConnectSystem. Each line in the file defines an operation and its parameters.
 */
public class FileDataLoader_Sec22_G9 {

    // Loads data from a given file and processes each line
    public static void loadData(UAEConnectSystem_Sec22_G9 system, String filename) throws UAEConnectException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(system, line.trim());
            }
        } catch (IOException e) {
            throw new UAEConnectException("Error loading data from file: " + e.getMessage());
        }
    }
    
    // Processes a single line of input and determines what type of data it represents
    private static void processLine(UAEConnectSystem_Sec22_G9 system, String line) throws UAEConnectException {
        if (line.isEmpty() || line.startsWith("#")) return; // Skip comments or empty lines
        
        String[] parts = line.split(",");
        if (parts.length < 3) return; // Ignore incomplete lines
        
        String operation = parts[0].trim().toUpperCase();
        
        try {
            switch (operation) {
                case "CONTRIBUTOR":
                    addContributorFromData(system, parts);
                    break;
                case "COLLABORATION":
                    addCollaborationFromData(system, parts);
                    break;
                case "PROJECT":
                    addProjectFromData(system, parts);
                    break;
                case "INTEREST":
                    addInterestFromData(system, parts);
                    break;
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not process line: " + line + " - " + e.getMessage());
        }
    }
    
    // Parses and adds contributor data to the system
    private static void addContributorFromData(UAEConnectSystem_Sec22_G9 system, String[] data) throws UAEConnectException {
        if (data.length < 5) return;
        
        String id = data[1].trim();
        String name = data[2].trim();
        ContributorType type = ContributorType.valueOf(data[3].trim().toUpperCase());
        String region = data[4].trim();
        
        Contributor_Sec22_G9 contributor;
        if (type == ContributorType.INDIVIDUAL) {
            String expertise = data.length > 5 ? data[5].trim() : "General";
            contributor = new IndividualContributor_Sec22_G9(id, name, region, expertise);
        } else {
            int memberCount = data.length > 5 ? Integer.parseInt(data[5].trim()) : 1;
            String focusArea = data.length > 6 ? data[6].trim() : "General";
            contributor = new OrganizationContributor_Sec22_G9(id, name, type, region, memberCount, focusArea);
        }
        
        system.addContributor(contributor);
        
        // Add optional interests if available
        for (int i = 7; i < data.length; i++) {
            system.addInterestToContributor(id, data[i].trim());
        }
    }
    
    // Parses and adds collaboration details between contributors
    private static void addCollaborationFromData(UAEConnectSystem_Sec22_G9 system, String[] data) throws UAEConnectException {
        if (data.length < 5) return;
        
        String contributor1Id = data[1].trim();
        String contributor2Id = data[2].trim();
        String projectId = data[3].trim();
        CollaborationType type = CollaborationType.valueOf(data[4].trim().toUpperCase());
        
        system.createCollaboration(contributor1Id, contributor2Id, projectId, type);
        
        // Add recorded interactions if specified
        if (data.length > 5) {
            int interactions = Integer.parseInt(data[5].trim());
            for (int i = 0; i < interactions; i++) {
                system.recordCollaborationInteraction(contributor1Id, contributor2Id, projectId);
            }
        }
    }
    
    // Parses and registers a project in the system
    private static void addProjectFromData(UAEConnectSystem_Sec22_G9 system, String[] data) throws UAEConnectException {
        if (data.length < 5) return;
        
        String projectId = data[1].trim();
        String title = data[2].trim();
        ProjectCategory category = ProjectCategory.valueOf(data[3].trim().toUpperCase());
        String region = data[4].trim();
        
        CommunityProject_Sec22_G9 project = new CommunityProject_Sec22_G9(projectId, title, category, region);
        
        if (data.length > 5) {
            project.setDescription(data[5].trim());
        }
        
        system.addProject(project);
    }
    
    // Adds an interest to a specific contributor
    private static void addInterestFromData(UAEConnectSystem_Sec22_G9 system, String[] data) throws UAEConnectException {
        if (data.length < 3) return;
        
        String contributorId = data[1].trim();
        String interest = data[2].trim();
        
        system.addInterestToContributor(contributorId, interest);
    }
}

