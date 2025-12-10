/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.*;

import org.jgrapht.Graph;

/*
  Main application class for UAE Connect - Community Network System.
  Provides a comprehensive console-based interface for managing community collaborations,
  analyzing network relationships, and generating insights. Features multiple menu levels
  for basic operations, network analysis, and advanced analytics.
 */
public class UAEConnectApplication_Sec22_G9 {
    private static UAEConnectSystem_Sec22_G9 system = new UAEConnectSystem_Sec22_G9();
    private static Scanner scanner = new Scanner(System.in);
    
    /*
      Main entry point for the UAE Connect application.
      Initializes the system, loads data, and starts the interactive menu loop.
     */
    public static void main(String[] args) {
        displayWelcomeBanner();
        try {
            loadDataFromFile();
        } catch (UAEConnectException e) {
            System.out.println(e);
        }
        
        // Main application loop
        while (true) {
            displayMainMenu();
            int choice = getMenuChoice();
            
            try {
                processMainChoice(choice);
            } catch (UAEConnectException e) {
                System.out.println("Error: " + e.getMessage());
                pressEnterToContinue();
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                pressEnterToContinue();
            }
        }
    }
   
    // Displays the welcome banner and system information.
    private static void displayWelcomeBanner() {
        System.out.println("****************************************************************");
        System.out.println("*                   UAE CONNECT - COMMUNITY NETWORK           *");
        System.out.println("*                 Community Engagement Analysis System         *");
        System.out.println("*                          CSC301 - Fall 2025                  *");
        System.out.println("****************************************************************");
        System.out.println();
    }
    
    // Displays the main menu with top-level options.
    private static void displayMainMenu() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*                   MAIN MENU                  *");
        System.out.println("************************************************");
        System.out.println("* 1. Basic Operations                          *");
        System.out.println("* 2. Network Analysis                          *");
        System.out.println("* 3. Advanced Features                         *");
        System.out.println("* 4. System Information                        *");
        System.out.println("* 0. Exit                                      *");
        System.out.println("************************************************");
        System.out.print("Choose an option (0-5): ");
    }
    
    // Processes the main menu choice and navigates to appropriate submenu.
    private static void processMainChoice(int choice) throws UAEConnectException {
        switch (choice) {
            case 1:
                basicOperationsMenu();
                break;
            case 2:
                networkAnalysisMenu();
                break;
            case 3:
                advancedFeaturesMenu();
                break;
            case 4:
                displaySystemInformation();
                break;
            case 0:
                exitApplication();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                pressEnterToContinue();
        }
    }
    
    // Displays and manages the basic operations submenu.
    private static void basicOperationsMenu() throws UAEConnectException {
        while (true) {
            System.out.println();
            System.out.println("************************************************");
            System.out.println("*              BASIC OPERATIONS                *");
            System.out.println("************************************************");
            System.out.println("* 1. Add New Contributor                       *");
            System.out.println("* 2. Create Collaboration                      *");
            System.out.println("* 3. Update Contributor Info                   *");
            System.out.println("* 4. Remove Contributor                        *");
            System.out.println("* 5. Remove Collaboration                      *");
            System.out.println("* 6. Add Project                               *");
            System.out.println("* 7. Add Interest to Contributor               *");
            System.out.println("* 8. View All Contributors                     *");
            System.out.println("* 9. View All Projects                         *");
            System.out.println("* 0. Back to Main Menu                         *");
            System.out.println("************************************************");
            System.out.print("Choose an option (0-9): ");
            
            int choice = getMenuChoice();
            if (choice == 0) break;
            
            processBasicOperationsChoice(choice);
        }
    }
    
    // Processes basic operations menu choices.
    private static void processBasicOperationsChoice(int choice) throws UAEConnectException {
        switch (choice) {
            case 1:
                addContributorInteractive();
                break;
            case 2:
                createCollaborationInteractive();
                break;
            case 3:
                updateContributorInteractive();
                break;
            case 4:
                removeContributorInteractive();
                break;
            case 5:
                removeCollaborationInteractive();
                break;
            case 6:
                addProjectInteractive();
                break;
            case 7:
                addInterestInteractive();
                break;
            case 8:
                viewAllContributors();
                break;
            case 9:
                viewAllProjects();
                break;
            default:
                System.out.println("Invalid choice.");
        }
        pressEnterToContinue();
    }
    
    // Displays and manages the network analysis submenu.
    private static void networkAnalysisMenu() throws UAEConnectException {
        while (true) {
            System.out.println();
            System.out.println("************************************************");
            System.out.println("*              NETWORK ANALYSIS                *");
            System.out.println("************************************************");
            System.out.println("* 1. View Engagement Rankings                  *");
            System.out.println("* 2. Detect Communities                        *");
            System.out.println("* 3. Find Shortest Path                        *");
            System.out.println("* 4. Check Network Connectivity                *");
            System.out.println("* 5. Find Key Influencers                      *");
            System.out.println("* 6. Find Bridge Contributors                  *");
            System.out.println("* 7. Display Network Structure                 *");
            System.out.println("* 0. Back to Main Menu                         *");
            System.out.println("************************************************");
            System.out.print("Choose an option (0-7): ");
            
            int choice = getMenuChoice();
            if (choice == 0) break;
            
            processNetworkAnalysisChoice(choice);
        }
    }
    
    // Processes network analysis menu choices.
    private static void processNetworkAnalysisChoice(int choice) throws UAEConnectException {
        switch (choice) {
            case 1:
                displayEngagementRankings();
                break;
            case 2:
                detectAndDisplayCommunities();
                break;
            case 3:
                findAndDisplayShortestPath();
                break;
            case 4:
                checkNetworkConnectivity();
                break;
            case 5:
                displayKeyInfluencers();
                break;
            case 6:
                displayBridgeContributors();
                break;
            case 7:
                system.displayNetwork();
                break;
            default:
                System.out.println("Invalid choice.");
        }
        pressEnterToContinue();
    }
    
    // Displays and manages the advanced features submenu.
    private static void advancedFeaturesMenu() throws UAEConnectException {
        while (true) {
            System.out.println();
            System.out.println("************************************************");
            System.out.println("*              ADVANCED FEATURES               *");
            System.out.println("************************************************");
            System.out.println("* 1. Collaboration Strength Analysis           *");
            System.out.println("* 2. Partnership Suggestions                   *");
            System.out.println("* 3. Regional Impact Analysis                  *");
            System.out.println("* 4. Under-serviced Regions                    *");
            System.out.println("* 0. Back to Main Menu                         *");
            System.out.println("************************************************");
            System.out.print("Choose an option (0-7): ");
            
            int choice = getMenuChoice();
            if (choice == 0) break;
            
            processAdvancedFeaturesChoice(choice);
        }
    }
    
    // Processes advanced features menu choices.
    private static void processAdvancedFeaturesChoice(int choice) throws UAEConnectException {
        switch (choice) {
            case 1:
                analyzeCollaborationStrength();
                break;
            case 2:
                partnershipSuggestions();
                break;
            case 3:
                regionalImpactAnalysis();
                break;
            case 4:
                identifyUnderServicedRegions();
                break;
            default:
                System.out.println("Invalid choice.");
        }
        pressEnterToContinue();
    }
    
    // ========== BASIC OPERATIONS IMPLEMENTATIONS ==========
    
    /*
      Interactive method to add a new contributor to the system.
      Handles both individual and organizational contributor types.
     */
    private static void addContributorInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*            ADD NEW CONTRIBUTOR               *");
        System.out.println("************************************************");
        
        System.out.print("Enter Contributor ID: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.println("Select Contributor Type:");
        System.out.println("1. INDIVIDUAL");
        System.out.println("2. NGO");
        System.out.println("3. SCHOOL");
        System.out.println("4. GOVERNMENT");
        System.out.println("5. CORPORATE");
        System.out.print("Choose type (1-5): ");
        
        int typeChoice = getMenuChoice();
        ContributorType type = null;
        switch (typeChoice) {
            case 1: type = ContributorType.INDIVIDUAL; break;
            case 2: type = ContributorType.NGO; break;
            case 3: type = ContributorType.SCHOOL; break;
            case 4: type = ContributorType.GOVERNMENT; break;
            case 5: type = ContributorType.CORPORATE; break;
            default: 
                System.out.println("Invalid type selection.");
                return;
        }
        
        System.out.print("Enter Region: ");
        String region = scanner.nextLine();
        
        Contributor_Sec22_G9 contributor;
        if (type == ContributorType.INDIVIDUAL) {
            System.out.print("Enter Expertise: ");
            String expertise = scanner.nextLine();
            contributor = new IndividualContributor_Sec22_G9(id, name, region, expertise);
        } else {
            System.out.print("Enter Member Count: ");
            int memberCount = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Focus Area: ");
            String focusArea = scanner.nextLine();
            contributor = new OrganizationContributor_Sec22_G9(id, name, type, region, memberCount, focusArea);
        }
        
        system.addContributor(contributor);
        System.out.println("Contributor added successfully!");
        
        // Add interests
        System.out.print("Add interests (comma separated, or press enter to skip): ");
        String interestsInput = scanner.nextLine();
        if (!interestsInput.trim().isEmpty()) {
            String[] interests = interestsInput.split(",");
            for (String interest : interests) {
                system.addInterestToContributor(id, interest.trim());
            }
            System.out.println("Interests added successfully!");
        }
    }
    
    // Interactive method to create a new collaboration between contributors.
    private static void createCollaborationInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*            CREATE COLLABORATION              *");
        System.out.println("************************************************");
        
        System.out.print("Enter First Contributor ID: ");
        String contributor1Id = scanner.nextLine();
        
        System.out.print("Enter Second Contributor ID: ");
        String contributor2Id = scanner.nextLine();
        
        System.out.print("Enter Project ID: ");
        String projectId = scanner.nextLine();
        
        System.out.println("Select Collaboration Type:");
        System.out.println("1. VOLUNTEERING");
        System.out.println("2. FUNDING");
        System.out.println("3. KNOWLEDGE_SHARING");
        System.out.println("4. RESOURCE_SHARING");
        System.out.println("5. JOINT_INITIATIVE");
        System.out.print("Choose type (1-5): ");
        
        int typeChoice = getMenuChoice();
        CollaborationType type = null;
        switch (typeChoice) {
            case 1: type = CollaborationType.VOLUNTEERING; break;
            case 2: type = CollaborationType.FUNDING; break;
            case 3: type = CollaborationType.KNOWLEDGE_SHARING; break;
            case 4: type = CollaborationType.RESOURCE_SHARING; break;
            case 5: type = CollaborationType.JOINT_INITIATIVE; break;
            default: 
                System.out.println("Invalid type selection.");
                return;
        }
        
        system.createCollaboration(contributor1Id, contributor2Id, projectId, type);
        System.out.println("Collaboration created successfully!");
    }
    
     // Interactive method to update contributor information.
    private static void updateContributorInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*          UPDATE CONTRIBUTOR INFO             *");
        System.out.println("************************************************");
        
        System.out.print("Enter Contributor ID to update: ");
        String contributorId = scanner.nextLine();
        
        System.out.print("Enter New Name: ");
        String newName = scanner.nextLine();
        
        System.out.print("Enter New Region: ");
        String newRegion = scanner.nextLine();
        
        system.updateContributor(contributorId, newName, newRegion);
        System.out.println("Contributor updated successfully!");
    }
    
    // Interactive method to remove a contributor from the system.
    private static void removeContributorInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*            REMOVE CONTRIBUTOR                *");
        System.out.println("************************************************");
        
        System.out.print("Enter Contributor ID to remove: ");
        String contributorId = scanner.nextLine();
        
        system.removeContributor(contributorId);
        System.out.println("Contributor removed successfully!");
    }
    
    // Interactive method to remove a specific collaboration.
    private static void removeCollaborationInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           REMOVE COLLABORATION               *");
        System.out.println("************************************************");
        
        System.out.print("Enter First Contributor ID: ");
        String contributor1Id = scanner.nextLine();
        
        System.out.print("Enter Second Contributor ID: ");
        String contributor2Id = scanner.nextLine();
        
        System.out.print("Enter Project ID: ");
        String projectId = scanner.nextLine();
        
        system.removeCollaboration(contributor1Id, contributor2Id, projectId);
        System.out.println("Collaboration removed successfully!");
    }
    
    // Interactive method to add a new community project.
    private static void addProjectInteractive() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*               ADD PROJECT                    *");
        System.out.println("************************************************");
        
        System.out.print("Enter Project ID: ");
        String projectId = scanner.nextLine();
        
        System.out.print("Enter Project Title: ");
        String title = scanner.nextLine();
        
        System.out.println("Select Project Category:");
        System.out.println("1. EDUCATION");
        System.out.println("2. HEALTH");
        System.out.println("3. ENVIRONMENT");
        System.out.println("4. SOCIAL_WELFARE");
        System.out.println("5. CULTURAL");
        System.out.println("6. TECHNOLOGY");
        System.out.print("Choose category (1-6): ");
        
        int categoryChoice = getMenuChoice();
        ProjectCategory category = null;
        switch (categoryChoice) {
            case 1: category = ProjectCategory.EDUCATION; break;
            case 2: category = ProjectCategory.HEALTH; break;
            case 3: category = ProjectCategory.ENVIRONMENT; break;
            case 4: category = ProjectCategory.SOCIAL_WELFARE; break;
            case 5: category = ProjectCategory.CULTURAL; break;
            case 6: category = ProjectCategory.TECHNOLOGY; break;
            default: 
                System.out.println("Invalid category selection.");
                return;
        }
        
        System.out.print("Enter Region: ");
        String region = scanner.nextLine();
        
        CommunityProject_Sec22_G9 project = new CommunityProject_Sec22_G9(projectId, title, category, region);
        system.addProject(project);
        System.out.println("Project added successfully!");
    }
    
    // Interactive method to add interests to a contributor.
    private static void addInterestInteractive() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*          ADD INTEREST TO CONTRIBUTOR         *");
        System.out.println("************************************************");
        
        System.out.print("Enter Contributor ID: ");
        String contributorId = scanner.nextLine();
        
        System.out.print("Enter Interest: ");
        String interest = scanner.nextLine();
        
        system.addInterestToContributor(contributorId, interest);
        System.out.println("Interest added successfully!");
    }
    
    // Displays all contributors in the system with detailed information.
    private static void viewAllContributors() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*              ALL CONTRIBUTORS                *");
        System.out.println("************************************************");
        
        List<Contributor_Sec22_G9> contributors = system.getAllContributors();
        if (contributors.isEmpty()) {
            System.out.println("No contributors found in the system.");
            return;
        }
        
        for (int i = 0; i < contributors.size(); i++) {
            Contributor_Sec22_G9 c = contributors.get(i);
            System.out.printf("%d. %s (%s) - %s%n", i + 1, c.getName(), c.getType(), c.getRegion());
            System.out.printf("   ID: %s | Projects: %d | Interests: %s%n", 
                c.getId(), c.getAssociatedProjects().size(), 
                String.join(", ", c.getInterests()));
            
            if (c instanceof IndividualContributor_Sec22_G9) {
                IndividualContributor_Sec22_G9 ind = (IndividualContributor_Sec22_G9) c;
                System.out.printf("   Expertise: %s | Volunteer Hours: %d%n", 
                    ind.getExpertise(), ind.getHoursVolunteered());
            } else if (c instanceof OrganizationContributor_Sec22_G9) {
                OrganizationContributor_Sec22_G9 org = (OrganizationContributor_Sec22_G9) c;
                System.out.printf("   Focus Area: %s | Members: %d%n", 
                    org.getFocusArea(), org.getMemberCount());
            }
            System.out.println();
        }
    }
    
    // Displays all projects in the system with detailed information.
    private static void viewAllProjects() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*                ALL PROJECTS                  *");
        System.out.println("************************************************");
        
        List<CommunityProject_Sec22_G9> projects = system.getAllProjects();
        if (projects.isEmpty()) {
            System.out.println("No projects found in the system.");
            return;
        }
        
        for (int i = 0; i < projects.size(); i++) {
            CommunityProject_Sec22_G9 p = projects.get(i);
            System.out.printf("%d. %s%n", i + 1, p.getTitle());
            System.out.printf("   ID: %s | Category: %s | Region: %s%n", 
                p.getProjectId(), p.getCategory(), p.getRegion());
            System.out.printf("   Status: %s | Participants: %d%n", 
                p.getStatus(), p.getParticipantIds().size());
            if (p.getDescription() != null && !p.getDescription().isEmpty()) {
                System.out.printf("   Description: %s%n", p.getDescription());
            }
            System.out.println();
        }
    }
    
    // ========== NETWORK ANALYSIS IMPLEMENTATIONS ==========
    
    // Displays engagement rankings based on degree centrality.
    private static void displayEngagementRankings() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           ENGAGEMENT RANKINGS                *");
        System.out.println("************************************************");
        
        List<Contributor_Sec22_G9> rankings = system.getEngagementRankings();
        if (rankings.isEmpty()) {
            System.out.println("No contributors found for ranking.");
            return;
        }
        
        System.out.println("Rankings based on number of collaborations (degree centrality):");
        System.out.println();
        
        for (int i = 0; i < rankings.size(); i++) {
            Contributor_Sec22_G9 c = rankings.get(i);
            int connections = 0;
            try {
                connections = system.getNetwork().degreeOf(c);
            } catch (Exception e) {
                connections = 0;
            }
            
            String rank = "";
            if (i == 0) rank = "1st ";
            else if (i == 1) rank = "2nd ";
            else if (i == 2) rank = "3rd ";
            else rank = (i + 1) + "th ";
            
            System.out.printf("%s. %s (%d connections)%n", rank, c.getName(), connections);
            System.out.printf("     %s | %s | Projects: %d%n", 
                c.getType(), c.getRegion(), c.getAssociatedProjects().size());
        }
    }

    // Detects and displays communities in the network.
    private static void detectAndDisplayCommunities() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           COMMUNITY DETECTION               *");
        System.out.println("************************************************");
        
        List<Set<Contributor_Sec22_G9>> communities = system.detectCommunities();
        
        System.out.printf("Found %d communities in the network%n", communities.size());
        System.out.println();
        
        for (int i = 0; i < communities.size(); i++) {
            Set<Contributor_Sec22_G9> community = communities.get(i);
            System.out.printf("Community %d (%d members):%n", i + 1, community.size());
            
            int count = 0;
            for (Contributor_Sec22_G9 member : community) {
                System.out.printf("   %s | %s", member.getName(), member.getType());
                if (++count % 3 == 0) System.out.println();
                else System.out.print(" | ");
            }
            if (count % 3 != 0) System.out.println();
            System.out.println();
        }
    }
    
    // Finds and displays the shortest path between two contributors.
    private static void findAndDisplayShortestPath() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*             SHORTEST PATH                   *");
        System.out.println("************************************************");
        
        System.out.print("Enter Start Contributor ID: ");
        String startId = scanner.nextLine();
        
        System.out.print("Enter End Contributor ID: ");
        String endId = scanner.nextLine();
        
        List<Contributor_Sec22_G9> path = system.findShortestPath(startId, endId);
        
        if (path.isEmpty()) {
            System.out.println("No path found between the specified contributors.");
            return;
        }
        
        System.out.println("Path found! Distance: " + (path.size() - 1) + " hops");
        System.out.println();
        System.out.println("Path:");
        
        for (int i = 0; i < path.size(); i++) {
            Contributor_Sec22_G9 c = path.get(i);
            if (i > 0) System.out.print(" -> ");
            System.out.printf("%s", c.getName());
        }
        System.out.println();
        
        System.out.println();
        System.out.println("Path Details:");
        for (int i = 0; i < path.size(); i++) {
            Contributor_Sec22_G9 c = path.get(i);
            System.out.printf("%2d. %s (%s - %s)%n", 
                i + 1, c.getName(), c.getType(), c.getRegion());
        }
    }
    
    // Checks and displays network connectivity status.
    private static void checkNetworkConnectivity() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*         NETWORK CONNECTIVITY               *");
        System.out.println("************************************************");
        
        boolean isConnected = system.isNetworkConnected();
        
        if (isConnected) {
            System.out.println("The network is fully connected!");
            System.out.println("All contributors can reach each other through collaborations.");
        } else {
            System.out.println("The network is not fully connected.");
            System.out.println("There are isolated groups of contributors.");
            
            List<Set<Contributor_Sec22_G9>> communities = system.detectCommunities();
            System.out.printf("The network is divided into %d separate components.%n", communities.size());
            
            // Show the largest community
            Set<Contributor_Sec22_G9> largest = Collections.max(communities, 
                (a, b) -> Integer.compare(a.size(), b.size()));
            System.out.printf("Largest community has %d members.%n", largest.size());
            
            // Show isolated contributors
            int isolatedCount = 0;
            for (Set<Contributor_Sec22_G9> community : communities) {
                if (community.size() == 1) isolatedCount++;
            }
            if (isolatedCount > 0) {
                System.out.printf("There are %d isolated contributors.%n", isolatedCount);
            }
        }
    }
    
    // Displays key influencers based on network centrality metrics.
    private static void displayKeyInfluencers() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*            KEY INFLUENCERS                  *");
        System.out.println("************************************************");
        
        List<Contributor_Sec22_G9> influencers = system.findKeyInfluencers();
        
        System.out.println("Top influencers based on network centrality and impact:");
        System.out.println();
        
        for (int i = 0; i < influencers.size(); i++) {
            Contributor_Sec22_G9 c = influencers.get(i);
            double influenceScore = c.calculateInfluenceScore();
            
            String rank = "";
            if (i == 0) rank = "1st ";
            else if (i == 1) rank = "2nd ";
            else if (i == 2) rank = "3rd ";
            else rank = (i + 1) + "th ";
            
            System.out.printf("%s. %s [Influence: %.2f]%n", rank, c.getName(), influenceScore);
            System.out.printf("     %s | %s | Projects: %d%n", 
                c.getType(), c.getRegion(), c.getAssociatedProjects().size());
        }
    }
    
    // Displays bridge contributors that connect different network communities.
    private static void displayBridgeContributors() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*          BRIDGE CONTRIBUTORS                *");
        System.out.println("************************************************");
        
        List<Contributor_Sec22_G9> bridges = system.findBridgeContributors();
        
        if (bridges.isEmpty()) {
            System.out.println("No bridge contributors found.");
            System.out.println("Bridge contributors connect different communities in the network.");
            return;
        }
        
        System.out.println("Bridge contributors (connect different communities):");
        System.out.println();
        
        for (int i = 0; i < bridges.size(); i++) {
            Contributor_Sec22_G9 c = bridges.get(i);
            System.out.printf("%d. %s%n", i + 1, c.getName());
            System.out.printf("     %s | %s | Critical for network connectivity%n", 
                c.getType(), c.getRegion());
        }
    }
    
    // ========== ADVANCED FEATURES IMPLEMENTATIONS ==========
    
    // Analyzes and displays collaboration strength metrics.
    private static void analyzeCollaborationStrength() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*       COLLABORATION STRENGTH ANALYSIS       *");
        System.out.println("************************************************");
        
        List<CollaborationStrength> strengths = system.analyzeCollaborationStrength();
        
        if (strengths.isEmpty()) {
            System.out.println("No collaborations found for analysis.");
            return;
        }
        
        // Display strongest collaborations
        System.out.println("Top 5 Strongest Collaborations:");
        System.out.println();
        
        List<Collaboration_Sec22_G9> strongest = system.getStrongestCollaborations(5);
        for (int i = 0; i < strongest.size(); i++) {
            Collaboration_Sec22_G9 collab = strongest.get(i);
            double strength = collab.calculateStrength();
            
            // Get contributors for this collaboration
            Contributor_Sec22_G9 c1 = null;
            Contributor_Sec22_G9 c2 = null;
            try {
                Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network = ((UAEConnectSystem_Sec22_G9) system).getNetwork();
                c1 = network.getEdgeSource(collab);
                c2 = network.getEdgeTarget(collab);
            } catch (Exception e) {
                // Skip if we can't get contributors
            }
            
            String strengthBar = getStrengthBar(strength);
            System.out.printf("%d. Strength: %.2f %s%n", i + 1, strength, strengthBar);
            if (c1 != null && c2 != null) {
                System.out.printf("   %s <-> %s%n", c1.getName(), c2.getName());
            }
            System.out.printf("   Project: %s | Type: %s%n", collab.getProjectId(), collab.getType());
            System.out.printf("   Interactions: %d | Shared Resources: %d%n", 
                collab.getInteractionFrequency(), collab.getSharedResources().size());
            System.out.println();
        }
        
        // Display weakest collaborations
        System.out.println("Top 5 Weakest Collaborations (Need Attention):");
        System.out.println();
        
        List<Collaboration_Sec22_G9> weakest = system.getWeakestCollaborations(5);
        for (int i = 0; i < weakest.size(); i++) {
            Collaboration_Sec22_G9 collab = weakest.get(i);
            double strength = collab.calculateStrength();
            
            Contributor_Sec22_G9 c1 = null;
            Contributor_Sec22_G9 c2 = null;
            try {
                Graph<Contributor_Sec22_G9, Collaboration_Sec22_G9> network = ((UAEConnectSystem_Sec22_G9) system).getNetwork();
                c1 = network.getEdgeSource(collab);
                c2 = network.getEdgeTarget(collab);
            } catch (Exception e) {
                // Skip if we can't get contributors
            }
            
            String strengthBar = getStrengthBar(strength);
            System.out.printf("%d. Strength: %.2f %s%n", i + 1, strength, strengthBar);
            if (c1 != null && c2 != null) {
                System.out.printf("   %s <-> %s%n", c1.getName(), c2.getName());
            }
            System.out.println("   Consider increasing interactions or adding shared resources");
            System.out.println();
        }
    }
    
    // Generates a visual strength bar for collaboration strength display.
    private static String getStrengthBar(double strength) {
        int bars = (int) (strength * 20);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 20; i++) {
            if (i < bars) {
                bar.append("*");
            } else {
                bar.append(" ");
            }
        }
        bar.append("]");
        return bar.toString();
    }
    
    // Provides partnership suggestions based on compatibility and network analysis.
    private static void partnershipSuggestions() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*          PARTNERSHIP SUGGESTIONS           *");
        System.out.println("************************************************");
        
        System.out.println("1. Suggest partnerships for specific contributor");
        System.out.println("2. Suggest partnerships by interest area");
        System.out.print("Choose an option (1-2): ");
        
        int choice = getMenuChoice();
        
        if (choice == 1) {
            System.out.print("Enter contributor ID: ");
            String contributorId = scanner.nextLine();
            
            List<PartnershipSuggestion> suggestions = system.suggestPotentialPartnerships(contributorId);
            
            if (suggestions.isEmpty()) {
                System.out.println("No partnership suggestions found for this contributor.");
                return;
            }
            
            System.out.println();
            System.out.println("Top Partnership Suggestions for " + 
                system.getContributorById(contributorId).getName() + ":");
            System.out.println();
            
            for (int i = 0; i < suggestions.size(); i++) {
                PartnershipSuggestion suggestion = suggestions.get(i);
                System.out.printf("%d. Match Score: %.2f%n", i + 1, suggestion.getOverallScore());
                System.out.printf("   %s <-> %s%n", 
                    suggestion.getContributor1().getName(), 
                    suggestion.getContributor2().getName());
                System.out.printf("   Compatibility: %.2f | Network Proximity: %.2f | Strategic Value: %.2f%n",
                    suggestion.getCompatibility(), 
                    suggestion.getNetworkProximity(), 
                    suggestion.getStrategicValue());
                System.out.println("   Common interests and complementary capabilities");
                System.out.println();
            }
            
        } else if (choice == 2) {
            System.out.print("Enter interest area: ");
            String interest = scanner.nextLine();
            
            List<PartnershipSuggestion> suggestions = system.suggestPartnershipsByInterest(interest);
            
            if (suggestions.isEmpty()) {
                System.out.println("No partnership suggestions found for interest: " + interest);
                return;
            }
            
            System.out.println();
            System.out.println("Partnership Suggestions for '" + interest + "':");
            System.out.println();
            
            for (int i = 0; i < suggestions.size(); i++) {
                PartnershipSuggestion suggestion = suggestions.get(i);
                System.out.printf("%d. Match Score: %.2f%n", i + 1, suggestion.getOverallScore());
                System.out.printf("   %s <-> %s%n", 
                    suggestion.getContributor1().getName(), 
                    suggestion.getContributor2().getName());
                System.out.printf("   Shared Interest: %s%n", interest);
                System.out.printf("   %s + %s%n", 
                    suggestion.getContributor1().getType(), 
                    suggestion.getContributor2().getType());
                System.out.println();
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    // Performs and displays regional impact analysis.
    private static void regionalImpactAnalysis() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*         REGIONAL IMPACT ANALYSIS           *");
        System.out.println("************************************************");
        
        RegionalImpact impact = system.analyzeRegionalImpact();
        impact.printReport();
        
        String topRegion = system.identifyMostEngagedRegion();
        System.out.println();
        System.out.println("Most Engaged Region: " + topRegion);
        
        // Show regional breakdown by metrics
        System.out.println();
        System.out.println("Regional Breakdown:");
        List<RegionData> regions = impact.getRegionDataList();
        for (RegionData region : regions) {
            double percentage = (region.getEngagementScore() / 
                regions.get(0).getEngagementScore()) * 100;
            System.out.printf("   %s: %.1f%% engagement (%d contributors, %d collaborations, %d projects)%n",
                region.getRegion(), percentage, region.getContributorCount(),
                region.getCollaborationCount(), region.getProjectCount());
        }
    }
 
    // Identifies and displays under-serviced regions based on engagement metrics.
    private static void identifyUnderServicedRegions() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*         UNDER-SERVICED REGIONS             *");
        System.out.println("************************************************");
        
        System.out.print("Enter engagement threshold (0.1-0.9, default 0.3): ");
        String thresholdInput = scanner.nextLine();
        double threshold = 0.3;
        try {
            if (!thresholdInput.trim().isEmpty()) {
                threshold = Double.parseDouble(thresholdInput);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, using default threshold 0.3");
        }
        
        List<String> underServiced = system.identifyUnderServicedRegions(threshold);
        
        if (underServiced.isEmpty()) {
            System.out.println("No under-serviced regions found!");
            System.out.println("All regions have adequate community engagement.");
            return;
        }
        
        System.out.println();
        System.out.println("Under-serviced Regions (engagement < " + (threshold * 100) + "% of maximum):");
        
        for (int i = 0; i < underServiced.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, underServiced.get(i));
        }
        
        System.out.println();
        System.out.println("Recommendations:");
        System.out.println("   - Target outreach programs in these regions");
        System.out.println("   - Establish new community hubs or partnerships");
        System.out.println("   - Provide incentives for cross-regional collaborations");
        System.out.println("   - Conduct community needs assessment in these areas");
    }
    
    // ========== FILE OPERATIONS IMPLEMENTATIONS ==========
    
    private static void loadDataFromFile() throws UAEConnectException {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           LOAD DATA FROM FILE              *");
        System.out.println("************************************************");
        
        String filename = "sample_data.txt";  
        system.loadFromFile(filename);
        System.out.println("Data loaded successfully from " + filename);
        System.out.println();
        
        // Display loaded data summary
        List<Contributor_Sec22_G9> contributors = system.getAllContributors();
        List<CommunityProject_Sec22_G9> projects = system.getAllProjects();
        List<Collaboration_Sec22_G9> collaborations = system.getAllCollaborations();
        
        System.out.println("Loaded Data Summary:");
        System.out.printf("   Contributors: %d%n", contributors.size());
        System.out.printf("   Projects: %d%n", projects.size());
        System.out.printf("   Collaborations: %d%n", collaborations.size());
    }
    
    // ========== SYSTEM INFORMATION ==========
    
    private static void displaySystemInformation() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           SYSTEM INFORMATION               *");
        System.out.println("************************************************");
        
        System.out.println();
        System.out.println("Current Network Statistics:");
        System.out.println();
        
        List<Contributor_Sec22_G9> contributors = system.getAllContributors();
        List<CommunityProject_Sec22_G9> projects = system.getAllProjects();
        List<Collaboration_Sec22_G9> collaborations = system.getAllCollaborations();
        
        System.out.printf("   Total Contributors: %d%n", contributors.size());
        System.out.printf("   Total Projects: %d%n", projects.size());
        System.out.printf("   Total Collaborations: %d%n", collaborations.size());
        
        // Contributor type breakdown
        Map<ContributorType, Integer> typeCount = new HashMap<>();
        for (Contributor_Sec22_G9 c : contributors) {
            typeCount.put(c.getType(), typeCount.getOrDefault(c.getType(), 0) + 1);
        }
        
        System.out.println();
        System.out.println("Contributor Types:");
        for (ContributorType type : typeCount.keySet()) {
            System.out.printf("   %s: %d%n", type, typeCount.get(type));
        }
        
        // Regional distribution
        Map<String, Integer> regionCount = new HashMap<>();
        for (Contributor_Sec22_G9 c : contributors) {
            regionCount.put(c.getRegion(), regionCount.getOrDefault(c.getRegion(), 0) + 1);
        }
        
        System.out.println();
        System.out.println("Regional Distribution:");
        for (String region : regionCount.keySet()) {
            System.out.printf("   %s: %d contributors%n", region, regionCount.get(region));
        }
        
        // Project categories
        Map<ProjectCategory, Integer> categoryCount = new HashMap<>();
        for (CommunityProject_Sec22_G9 p : projects) {
            categoryCount.put(p.getCategory(), categoryCount.getOrDefault(p.getCategory(), 0) + 1);
        }
        
        System.out.println();
        System.out.println("Project Categories:");
        for (ProjectCategory category : categoryCount.keySet()) {
            System.out.printf("   %s: %d projects%n", category, categoryCount.get(category));
        }
        
        // Network metrics
        System.out.println();
        System.out.println("Network Metrics:");
        boolean isConnected = system.isNetworkConnected();
        System.out.printf("   Network Connectivity: %s%n", isConnected ? "Connected" : "Fragmented");
        
        List<Set<Contributor_Sec22_G9>> communities = system.detectCommunities();
        System.out.printf("   Communities Detected: %d%n", communities.size());
        
        if (!communities.isEmpty()) {
            int largestCommunity = communities.stream().mapToInt(Set::size).max().orElse(0);
            System.out.printf("   Largest Community: %d members%n", largestCommunity);
        }
        
        double avgCollaborations = collaborations.size() / (double) Math.max(1, contributors.size());
        System.out.printf("   Average Collaborations per Contributor: %.1f%n", avgCollaborations);
        
        pressEnterToContinue();
    }
    
    // ========== UTILITY METHODS ==========
    
    private static int getMenuChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
    
    private static void exitApplication() {
        System.out.println();
        System.out.println("************************************************");
        System.out.println("*           THANK YOU FOR USING              *");
        System.out.println("*             UAE CONNECT!                   *");
        System.out.println("************************************************");
        System.out.println();
        System.out.println("Community Engagement Network Analysis System");
        System.out.println("CSC301 - Data Structures and Algorithms - Fall 2025");
        System.out.println();
        try {
        system.saveToFile("sample_data.txt");
        } catch (UAEConnectException e) {
            System.out.println(e);
        }
        System.exit(0);
    }
}
