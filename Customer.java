class Customer {
	private String customerID;   
    private String name;         
    private String address;      
    private String phone;
    
    public Customer(String customerID, String name, String address, String phone) {
        this.customerID = customerID;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }
    
    public String getId() {
    	return customerID;
    }
    
    public String getName() {
    	return name;
    }
    public String getAddress() {
    	return address;
    }
    public String getPhone() {
    	return phone;
    }
    
    public String toString() {
    	return "Customer: " + name + "\n"+ "Address: " + address + "\n"+ "Phone: " + phone;
    }
    
    public Invoice purchaseVehicle(Invoice invoice) {
        if (invoice != null) {
            invoice.setCustomer(this);
        }
        return invoice;
    }
}
