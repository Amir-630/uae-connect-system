/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

/*
  Represents an organizational contributor in the UAE Connect system.
  Extends the base Contributor class with organization-specific properties
  like member count and focus area. Used for NGOs, schools, government
  entities, and corporate organizations.
 */
public class OrganizationContributor_Sec22_G9 extends Contributor_Sec22_G9 {
    private int memberCount;
    private String focusArea;

    // Constructor initializes organizational contributor with member count and focus area
    public OrganizationContributor_Sec22_G9(String id, String name, ContributorType type, 
                                  String region, int memberCount, String focusArea) {
        super(id, name, type, region);
        this.memberCount = memberCount;
        this.focusArea = focusArea;
    }

    // Getter and setter methods for organization-specific properties
    public int getMemberCount() { return memberCount; }
    public void setMemberCount(int count) { this.memberCount = count; }
    public String getFocusArea() { return focusArea; }
    public void setFocusArea(String area) { this.focusArea = area; }

    /*
      Calculate influence score for organizational contributors based on:
      - Number of associated projects (150% weight per project)
      - Member count (0.1% weight per member)
      Organizations typically have greater impact per project due to resources
     */
    @Override
    public double calculateInfluenceScore() {
        return getAssociatedProjects().size() * 1.5 + memberCount * 0.001;
    }
}
