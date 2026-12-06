package password_manager;

public class Account {
	private String site;
    private String username;
    private String password;
    
    String getSite() {return site;}
    String getUsername() {return username;}
    String getPassword() {return password;}
    
    Account(String site,String username,String password) {
    	this.site = site;
    	this.username = username;
    	this.password = password;
    }
    
    public String toString() {
   	 return "Site: " + site + " |Username: " + username + " |Password: " + password;
    }
    
    public String toStringLocked() {
    	return "Site: " + site + " |Username: " + username + " |Password: " + password.replaceAll(password,"******");
    }
    
    public String toStringSaving() {
    	return site + "," + username + "," + password;
    }
}
