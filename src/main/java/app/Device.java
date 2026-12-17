package app;

public class Device {
    private int id;
    private String customer, name, serial, problem, status;
    private double price;

    public Device(int id, String customer, String name, String serial, String problem, String status, double price) {
        this.id = id;
        this.customer = customer;
        this.name = name;
        this.serial = serial;
        this.problem = problem;
        this.status = status;
        this.price = price;
    }
    
    public Device(String customer, String name, String serial, String problem, String status, double price) {
        this.customer = customer;
        this.name = name;
        this.serial = serial;
        this.problem = problem;
        this.status = status;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getName() {
        return name;
    }

    public String getSerial() {
        return serial;
    }

    public String getProblem() {
        return problem;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (" + serial + ")";
    }
    
    public Object[] getProperties() {
        return new Object[] {id, customer, name, serial, problem, status, price};
    }
    
    public String getCSVProperties() {
        return id + ";" + customer + ";" + name + ";" + serial + ";" + problem + ";" + status + ";" + price;
    }
}
