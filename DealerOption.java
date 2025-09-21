
public class DealerOption {
	
	private String optionCode;
    private String description;
    private double price;
    
    public DealerOption(String optionCode, String description, double price) {
        this.optionCode = optionCode;
        this.description = description;
        this.price = price;
    }
    public String getOptionCode() { 
    	return optionCode; 
    	}
    public String getDescription() { 
    	return description; 
    	}
    public double getPrice() { 
    	return price; 
    	}

    
    public void addOptionToInvoice(Invoice invoice){
    	if (invoice != null) {
        	invoice.addDealerOption(this);

    	}
    }
    
    public String toString() {
    	return "[Option code: " + optionCode +"] " + description+ ": " + price;
    	
       }
    }

