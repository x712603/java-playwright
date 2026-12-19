public class ElectricVehicle extends Vehicle {

    String battery;
    String capability;
    boolean gas;
    String[] components;  //Array Type of variable - This holds multiple values

    // Class inheritance, properties of Class inheritance. OOPs (Object oriented programing)
    // Constructor, getter and setter in constructor and their usage,

    // 11/1/26- class note
// OOps: Object oriented Programing
//Parent Class: Vehicle
//Child Class: ElectricVehicle
//what is Super class refer to in Vehicle class?  Ans: Vehicle

// Created empty constructor:   public ElectricVehicle(){}
// introduce parameter:  public ElectricVehicle(String battery){}
// String[] components:  //Array Type of variable - This [] holds multiple values
// Initialize the value:

    //How to implement super class's object
public ElectricVehicle(String battery,
                       String capability,
                       boolean gas,
                       String[] components){


    this.battery = battery;
    this.capability = capability;
    this.gas = gas;
    this.components = components;

}

    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }

    public String getCapability() {
        return capability;
    }

    public void setCapability(String capability) {
        this.capability = capability;
    }

    public boolean isGas() {
        return gas;
    }

    public void setGas(boolean gas) {
        this.gas = gas;
    }

    public String[] getComponents() {
        return components;
    }

    public void setComponents(String[] components) {
        this.components = components;
    }

    public ElectricVehicle(String battery,
                           String capability,
                           boolean gas,
                           String[] components, String vin){

        this.battery = battery;
        this.capability = capability;
        this.gas = gas;
        this.components = components;
        super.vin = vin;

    }


    public ElectricVehicle(){

    }



}
