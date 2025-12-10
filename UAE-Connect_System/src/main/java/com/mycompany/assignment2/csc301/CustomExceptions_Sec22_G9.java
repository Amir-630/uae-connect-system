/*
Group members:
* Amir Kelifa Abadura    1093906
* Samuel Alene Tilahun   1093895
* Siyu Wolde Negara      1093893
*/
package com.mycompany.assignment2.csc301;


/*
  Base exception class for UAE Connect system operations.
  Provides a common parent for all custom exceptions in the system.
 */
class UAEConnectException extends Exception {
    public UAEConnectException(String message) {
        super(message);
    }
}

/*
  Exception thrown when a requested contributor cannot be found in the system.
 */
class ContributorNotFoundException extends UAEConnectException {
    public ContributorNotFoundException(String contributorId) {
        super("Contributor not found: " + contributorId);
    }
}

/*
  Exception thrown when attempting to create a collaboration that already exists.
 */
class CollaborationExistsException extends UAEConnectException {
    public CollaborationExistsException(String contributor1, String contributor2, String projectId) {
        super("Collaboration already exists between " + contributor1 + " and " + contributor2 + " for project " + projectId);
    }
}

/*
  Exception thrown for invalid operations that violate system constraints or business rules.
 */
class InvalidOperationException extends UAEConnectException {
    public InvalidOperationException(String message) {
        super(message);
    }
}
