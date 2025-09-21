import java.util.*;


public class Invoice {
	
    private String invoiceID;
    private Date date;            
    private double finalPrice;
	private Vehicle vehicle;
	private List<DealerOption> options = new ArrayList<>();
	private TradeInVehicle tradeinvehicle;
	private Salesperson salesperson;
	private Customer customer;
	
    
    public Invoice(String invoiceID, Vehicle vehicle, Salesperson salesperson , Customer customer , Date date) {
        this.invoiceID = invoiceID;
        this.date = date;
        this.vehicle = vehicle;
        this.salesperson = salesperson;
        this.customer = customer; 
    }
    
    
    
    
    public void setTradeInVehicle(TradeInVehicle trade) {
        this.tradeinvehicle = trade;
    }
    public void setCustomer(Customer c) {
        this.customer = c;
    }
    public void setSalesperson(Salesperson s) {
        this.salesperson = s;
    }
    public void addDealerOption(DealerOption option) {
        if (option != null) options.add(option);
    }
    public List<DealerOption> getDealerOptions() {
        return options;
    }
    public double getFinalPrice() {
        return finalPrice;
    }
    
    public double calculateTotal() {
        double total = 0.0;
        if (vehicle != null) {
        	total += vehicle.getBaseCost();
        }
        if (tradeinvehicle != null) {
        	total -= tradeinvehicle.getAllowance();
        }
        finalPrice = total;
        return total;
    }
     
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("------------------------INVOICE------------------------").append("\n");
        sb.append("Invoice ID: ").append(invoiceID).append("\n");
        sb.append("Date: ").append(date).append("\n").append("\n");

        if (customer != null) {
        	sb.append(customer.toString()).append("\n").append("\n");
        }
        if (salesperson != null) {
        	sb.append(salesperson.toString()).append("\n").append("\n");
        }
        if (vehicle != null) {
        	sb.append(vehicle.toString()).append("\n").append("\n");
        }

        sb.append("Dealer Options:\n");
        if (options.isEmpty()) {
            sb.append("none");
        } else {
            for (DealerOption opt : options) {
                sb.append(opt.toString()).append("\n");
            }
        }
        sb.append("\n");
        
        if (tradeinvehicle != null) {
        	sb.append(tradeinvehicle.toString()).append("\n").append("\n");
        }

        sb.append("Final Price: ").append(finalPrice).append("\n");
        sb.append("------------------------INVOICE------------------------");
        return sb.toString();
    }

	
     
     

	

}
