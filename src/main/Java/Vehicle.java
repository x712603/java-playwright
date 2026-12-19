public class Vehicle {

    // Class - data and action.  Class is a blueprint
    //data - variables
    //action - methods

    // we declare a variable.
    //data - variables and action - methods
    private String brand;
    private String color;
    private String model;
    private int year;
    String vin;

    //Constractor- (Vehicle)- is a method, but very special kind of method and it does
    // initialize all values that you have created. Purpose is to initialize the vale.
    //it gets the same name as the class name
    public Vehicle(String brand, String color, String model, int year) {
        this.brand = brand;  // initializing the variable.  Taking reference as a value
        this.color = color; // pass by value.   Pass by reference
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;}

    public String getModel() {
        return model;}

    public int getYear() {
        return year;}

    public String getColor() {
        return color;}


    public void setYear(int year) {this.year = year;}

    public void setModel(String model) {this.model = model;}

    public void setColor(String color) {this.color = color;}

    public void setBrand(String brand) {this.brand = brand;}

    public Vehicle() {
    }

    public Vehicle(String brand, String color, String model) {  //method parameter
        this.brand = brand;
        this.color = color;
        this.model = model;
    }

    public void introduceYourVehicle(){
        System.out.println("Brand is " + getBrand() + "color is " + getColor()
                + "Model is " + getModel());

    }
//    Vehicle("Toyota","black","Camry",2025); // Adam
//Vehicle("Honda","Red","Civic",2000); // John
//    public void introduceYourVehicle() {
    }