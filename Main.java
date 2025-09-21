import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        Vehicle v = new Vehicle("VE-061","Holiday Travel Vehicle","Model-X",2025,"Build Your Dream",850000.00);
        Customer c = new Customer("C-001", "Veerakron No-in", "Bangkok", "081-234-5678");
        Salesperson s = new Salesperson("S-100", "John Cena.");
        TradeInVehicle trade = new TradeInVehicle("TR-9988", "Toyota", "Camry", 2018, 180000.00);
        Invoice inv = new Invoice("INV-191", v, s, c, new Date());

        inv.setCustomer(c);
        s.prepareInvoice(inv);          
        inv.setTradeInVehicle(trade);   
       
        DealerOption opt1 = new DealerOption("OPT-NAV", "Built-in Navigation", 25000.00);
        DealerOption opt2 = new DealerOption("OPT-CAM", "Rear Camera", 12000.00);
        opt1.addOptionToInvoice(inv);
        opt2.addOptionToInvoice(inv);

        inv.calculateTotal();

        System.out.println(inv.toString());
    }
}
