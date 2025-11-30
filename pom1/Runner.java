package pom1;

public class Runner extends Baseclass {
	
	public static void main(String[] args) {
		
		openChrome();
	    maximize();
	    launchURL("https://demo.automationtesting.in/Register.html\r\n");
		
		Login l = new Login();
		passTheValue(l.getFirstname(), "dhanush");
		passTheValue(l.getLastname(), "kumar");
		
		
		
		
	}

}
