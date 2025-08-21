package Com.Upcasting;

public class DeveloperApp {

	public static void main(String[] args) {
		Developer dev;
		BackendDeveloper bd=new BackendDeveloper();
		dev=bd;				// Upcasting -- assigning the BackendDeveloper object to Developer dev reference
		dev.attendMeeting();  // Calling the inherited method
		dev.project();        // Calling the Overridden method
		dev.learnJava();	  // Calling the child-Specific method
		
		DatabaseDeveloper dd=new DatabaseDeveloper();
		dev=dd;				// Upcasting -- assigning the DatabaseDeveloper object to Developer dev reference
		dev.attendMeeting();  // Calling the inherited method
		dev.project();        // Calling the Overridden method
		dev.learnSQL();	  // Calling the child-Specific method
		
		WebDeveloper wb=new WebDeveloper();
		dev=wb;				// Upcasting -- assigning the WebDeveloper object to Developer dev reference
		dev.attendMeeting();  // Calling the inherited method
		dev.project();      /// Calling the Overridden method
		dev.learnHTML();	  // Calling the child-Specific method
		
		

	}

}
