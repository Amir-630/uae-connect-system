/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/*
  Provides file-based data persistence functionality for the UAE Connect system.
  Handles saving system data (contributors and projects) to CSV-formatted files
  for backup and data exchange purposes.
 */
public class FileDataSaver_Sec22_G9 {
    // Saves all system data (contributors and projects) to a specified file in CSV format.

    public static void saveData(UAEConnectSystem_Sec22_G9 system, String filename) throws UAEConnectException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Save contributors section
            for (Contributor_Sec22_G9 contributor : system.getAllContributors()) {
                writer.print("CONTRIBUTOR," + contributor.getId() + "," + contributor.getName() + ",");
                writer.print(contributor.getType() + "," + contributor.getRegion());
                
                // Handle different contributor types with type-specific fields
                if (contributor instanceof IndividualContributor_Sec22_G9) {
                    IndividualContributor_Sec22_G9 ind = (IndividualContributor_Sec22_G9) contributor;
                    writer.print("," + ind.getExpertise());
                } else if (contributor instanceof OrganizationContributor_Sec22_G9) {
                    OrganizationContributor_Sec22_G9 org = (OrganizationContributor_Sec22_G9) contributor;
                    writer.print("," + org.getMemberCount() + "," + org.getFocusArea());
                }
                
                // Save all interests associated with the contributor
                for (String interest : contributor.getInterests()) {
                    writer.print("," + interest);
                }
                writer.println();
            }
            
            // Save projects section
            for (CommunityProject_Sec22_G9 project : system.getAllProjects()) {
                writer.print("PROJECT," + project.getProjectId() + "," + project.getTitle() + ",");
                writer.print(project.getCategory() + "," + project.getRegion());
                if (project.getDescription() != null) {
                    writer.print("," + project.getDescription());
                }
                writer.println();
            }
            
        } catch (IOException e) {
            throw new UAEConnectException("Error saving data to file: " + e.getMessage());
        }
    }
}