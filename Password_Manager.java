package password_manager;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Password_Manager {
	private ArrayList<Account> accountlist = new ArrayList<>();
	static Scanner sc = new Scanner(System.in); 
	File f = new File("Accounts.txt");
	

     public void addAccount() {
    	 System.out.println("Type the site: ");
    	 String nSite = sc.nextLine();
    	 
    	 System.out.println("Type the username: ");
    	 String nUsername = sc.nextLine();
    	 
    	 System.out.println("Type the password: ");
    	 String nPassword = sc.nextLine();
    	 
    	 Account a = new Account(nSite,nUsername,nPassword);
    	 accountlist.add(a);
     }
     
     public void removeAccount() {
    	 if(accountlist.isEmpty()) {
    		 System.err.println("List is empty");
    	 } else {
    		 boolean found = false;
    		 
    		 System.out.println("Type the username of the account: ");
    		 String searchAccount = sc.nextLine();
    		 
    		 for(Account a : accountlist) {
    			 if(a.getUsername().equals(searchAccount)) {
    				 found = true;
    				 System.out.println("Type the password: ");
    				 String controlPassword = sc.nextLine();
    				 if(controlPassword.equals(a.getPassword())) {
    					 accountlist.remove(a);
    					 System.out.println("Account was removed succsesfuly");
    					 break;
    				 } else {
    					 System.out.println("Acces Denied");
    					 break;
    				 }
    					 
    				 
    			 }
    		 }
    		 if(!found) {
    			 System.out.println("Account was not founded");
    		 }
    		 
    	 }
     }
     
     public void findAccount() {
    	 if(accountlist.isEmpty()) {
    		 System.err.println("List is empty");
    	 } else {
    		boolean found = false;
    		
    		System.out.println("Type the username of the account:  ");
    		String searchAccount = sc.nextLine();
    		for(Account a : accountlist) {
    			if(searchAccount.equals(a.getUsername())) {
    				found = true;
    				System.out.println("Type the password: ");
    				String controlPassword = sc.nextLine();
    				if(controlPassword.equals(a.getPassword())) {
   					 System.out.println(a.toString());
   					 break;
   				 } else {
   					 System.out.println("Acces Denied");
   					 break;
   				 }
    			}
    		}
    		if(!found) {
   			 System.out.println("Account was not founded");
   		 }
    	 }
     }
     
     public void showAllAccounts() {
    	 if(accountlist.isEmpty()) {
    		 System.err.println("List is empty");
    	 } else {
    		 for(Account a : accountlist) {
    			 System.out.println(a.toStringLocked());
    		 }
    	 }
     }
     
     public void saveToFile() throws IOException {
    	 if(accountlist.isEmpty()) {
    		 System.err.println("nothing to save");
    	 } else {
    		 
    		   try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
    				 for(Account a : accountlist) {
    					 bw.write(a.toStringSaving());
    					 bw.newLine();
    				 }
    			 } catch (Exception e) {
    				 System.err.println("Error");
    				 e.printStackTrace();
    			 }
    		 } 
    		 
    		 
    		 
    	 
    	 System.out.println("Data were saved succesfuly");
     }
     
     public void loadFromFile() throws IOException {
    	 try (BufferedReader br = new BufferedReader(new FileReader(f))) {
    			 accountlist.clear();
    			 String line;
    			 while((line = br.readLine()) != null) {
    				 String[] parts = line.split(",");
    				 Account a = new Account(parts[0],parts[1],parts[2]);
    				 accountlist.add(a);
    			 }
    		 } catch (Exception e) {
				 System.err.println("Error");
				 e.printStackTrace();
			 }
    	 
     }
}

