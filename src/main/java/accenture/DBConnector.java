package accenture;

public  class DBConnector {
	
	private static DBConnector db=null;
// singleton class- private constructor- having one object will be created 	
	
    private DBConnector() {
    	System.out.println("DB connecter");
    }
    
    public static DBConnector createInstance() {
    	if(db==null) {
    	   db= new DBConnector();
    } 
    	return db;
    }
}
