/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;

import java.util.Date;

/*
 Interface for all entities that can be uniquely identified in the system
 */
public interface Identifiable_Sec22_G9 {
    String getId();
    String getName();
    String getType();
    Date getCreatedDate();
    void updateLastModified();
}
