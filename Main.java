package password_manager;

import java.io.IOException;

public class Main  {
    public static void main(String[] args) throws IOException {
    	Password_Manager p = new Password_Manager();
    	while(true) {
    		System.out.println("1 Add account\r\n"
    				+ "2 Show accounts\r\n"
    				+ "3 Find account\r\n"
    				+ "4 Delete account\r\n"
    				+ "5 Save\r\n"
    				+ "6 Load\r\n"
    				+ "7 Exit\r\n"
    				+ "Choose: ");
    		String choice = Password_Manager.sc.nextLine().toLowerCase();
    		switch(choice) {
    		case "1","add account" -> p.addAccount();
    		case "2","show account" -> p.showAllAccounts();
    		case "3","find account" -> p.findAccount();
    		case "4","delete account" -> p.removeAccount();
    		case "5","save" -> p.saveToFile();
    		case "6","load" -> p.loadFromFile();
    		case "7","exit" -> {
    			System.out.println("Closing...");
    			Password_Manager.sc.close();
    			return;
    		}
    		}
    	}
    }
}
