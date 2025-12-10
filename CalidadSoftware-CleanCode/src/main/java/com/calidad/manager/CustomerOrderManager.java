import java.util.ArrayList;
import java.util.List;

/**
 * Manages customer and order information.
 * Refactored version following Clean Code principles.
 */
public class CustomerOrderManager {
    private final List<String> customers;
    private final List<String> orders;
    
    public CustomerOrderManager() {
        this.customers = new ArrayList<>();
        this.orders = new ArrayList<>();
    }
    
    /**
     * Adds a new customer.
     * @param customerName the customer name
     */
    public void addCustomer(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        customers.add(customerName);
        System.out.println("Added customer: " + customerName);
    }
    
    /**
     * Adds a new order.
     * @param orderDetails the order details
     */
    public void addOrder(String orderDetails) {
        if (orderDetails == null || orderDetails.trim().isEmpty()) {
            throw new IllegalArgumentException("Order details cannot be empty");
        }
        orders.add(orderDetails);
        System.out.println("Order added: " + orderDetails);
    }
    
    /**
     * Processes orders for a customer.
     * @param customerName the customer name
     */
    public void processOrdersForCustomer(String customerName) {
        System.out.println("Processing orders for: " + customerName);
        
        if (orders.isEmpty()) {
            System.out.println("No orders to process");
            return;
        }
        
        for (String order : orders) {
            processOrder(order);
        }
    }
    
    private void processOrder(String order) {
        System.out.println("Processing order: " + order);
    }
    
    /**
     * Generates a complete report.
     */
    public void generateReport() {
        generateCustomerReport();
        generateOrderReport();
    }
    
    private void generateCustomerReport() {
        System.out.println("\n=== Customer Report ===");
        if (customers.isEmpty()) {
            System.out.println("No customers");
            return;
        }
        for (String customer : customers) {
            System.out.println("Customer: " + customer);
        }
    }
    
    private void generateOrderReport() {
        System.out.println("\n=== Order Report ===");
        if (orders.isEmpty()) {
            System.out.println("No orders");
            return;
        }
        for (String order : orders) {
            System.out.println("Order: " + order);
        }
    }
    
    public static void main(String[] args) {
        CustomerOrderManager manager = new CustomerOrderManager();
        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");
        manager.addOrder("Order1");
        manager.addOrder("Order2");
        manager.processOrdersForCustomer("John Doe");
        manager.generateReport();
    }
}