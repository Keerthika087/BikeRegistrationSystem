
import java.util.Scanner;
import java.util.InputMismatchException;

 class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String message) {
        super(message);
    }
}

class InvalidMobileException extends RuntimeException {
    public InvalidMobileException(String message) {
        super(message);
    }
}

class InvalidRegNoException extends RuntimeException {
    public InvalidRegNoException(String message) {
        super(message);
    }
}

class InvalidOwnerIdException extends RuntimeException {
    public InvalidOwnerIdException(String message) {
        super(message);
    }
}


class Owner{
     private int id;
	 private String name;
	 private int age;
	 private String emailId;
	 private String MobilNo;
	 private String RegNo;
	 
	 
	 public int getid(){
	     return id; 
	 }
	 public String getname(){
	     return name; 
	 }
	 public int getage(){
	     return age; 
	 }
	 public String getemailId(){
		 return emailId;
	 }
	 public String getMobilno(){
		 return MobilNo;
	 }
	 public String getregno(){
		 return RegNo;
	 }
	 

    public Owner details(){
		
		Scanner sc=new Scanner(System.in);
		
		 try{
		      System.out.println("Enter Your Id");
		      id=sc.nextInt(); 
		      sc.nextLine();
		      System.out.println("Enter Your Name");
              String nameref = sc.nextLine();
              if(nameref != null && !nameref.trim().isEmpty() && nameref.matches("[a-zA-Z]+")) {
              name = nameref; 
          }  
	     else {
              System.out.println("Invalid name: must be non-empty and contain only letters.");
          }
		       
			   
	          System.out.println("Enter Your Age");
		      age=sc.nextInt(); 
			  sc.nextLine();
			  System.out.print("Enter Email ID: ");
              emailId = sc.nextLine();
              if (!emailId.endsWith("@gmail.com")) {
				  
                  throw new InvalidEmailException("Email must end with @gmail.com.");
			  
               }
			   
			   System.out.println("Enter Your Mobile Number");
			   MobilNo=sc.nextLine();
			   if (!MobilNo.matches("\\d{10}")) {
                 throw new InvalidMobileException("Mobile number must be exactly 10 digits.");
               }
			   
			   System.out.println("Enter your Register Number");
			   RegNo=sc.nextLine();
			   if (!RegNo.matches("TN\\d{4}")) {
                   throw new InvalidRegNoException("Registration number must start with 'TN' followed by 4 digits.");
			   }
		 
		}
		catch(InputMismatchException ex){
			details();
			
			
		}
		catch(InvalidEmailException ex){
			System.out.println( ex.getMessage());

			details();
		}
		catch (InvalidMobileException e) {
			System.out.println(e.getMessage());

                   details();
         }
		 
		 catch(InvalidRegNoException e){
			 
			 System.out.println(e.getMessage());
			 details();
		 }

		
	
		
	 return this;	
		
	}
	void display(){
				 System.out.println("ID: " +getid());
                 System.out.println("Name: " +getname());
                 System.out.println("Age: " +getage());
                 System.out.println("Email: " +getemailId());
                 System.out.println("Mobile: " +getMobilno());
                 System.out.println("Reg No: " +getregno());
	}

}


public class BikeRegisterSystem{
	
	
	
       public static void main(String args[]){
		   
		    Owner[] ownerDetails = new Owner[2];
			 
			for (int i = 0; i < ownerDetails.length; i++) {
            System.out.println(" Enter details for Owner " + (i + 1));
            Owner owner1 = new Owner();
            ownerDetails[i] = owner1.details(); 
             }
		     for (Owner ownerdetails : ownerDetails) {
			     
                 ownerdetails.display();
				 
				 System.out.println();
                 

			 }
		         
				 
		   Scanner sc = new Scanner(System.in);
           System.out.print("Enter the Owner ID to search: ");
           int searchId = sc.nextInt();

           boolean found = false;
             for (int i = 0; i < ownerDetails.length; i++) {
            if (ownerDetails[i].getid() == searchId) {
                  System.out.println("Owner found:");
                 ownerDetails[i].display();
                  found = true;
                      break;
                     }
                    }

                 if (!found) {
                     throw new InvalidOwnerIdException("Owner with ID " + searchId + " not found.");
                 }

		   
		   
		}
	   
	   
	  

}