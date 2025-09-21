
public class Salesperson {
	 private String salespersonID;  
	 private String name; 
	 
	 public Salesperson(String salespersonID, String name) {
	        this.salespersonID = salespersonID;
	        this.name = name;
	 }
	 public String getName() {
		 return name;
	 }
	
	    
	 public void prepareInvoice(Invoice invoice) {
		invoice.setSalesperson(this);
	    }
	 public String toString() {
		 return "Salesperson: " + name + "(" + salespersonID + ")";
	 }
	 
}
