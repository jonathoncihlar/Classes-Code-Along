/**
 * Tracks state for a vehicle: mileage and current fuel.
 * @author Jonny C.
 * @version 1.0
 * @since September 2025
 */


public class Vehicle {

        /** the vehicle make */
    public String make;

        /** vehicle */
    public String model;

        /** year */
    public int year;

        /** mileage */
    public double mileage = 0.0;

        /** how much fuel the car has */
    public double currentFuel;

        /** fuel capacity */
    public double fuelCapacity;

        /** fuel efficiency */
    public double fuelEfficiency;

    /**
     * @param mk The make of the vehicle
     * @param mdl The model of the vehicle
     * @param yr The year
     * @param mlg The mileage
     * @param currFuel the current fuel level
     * @param fuelCap the max fuel that the vehicle has
     * @param fuelEfic how many miles per gallon of fuel the car gets
     */
    public Vehicle(String mk, String mdl, int yr, double mlg, 
                    double currFuel, double fuelCap, double fuelEffic) {

        make = mk;
        model = mdl;
        year = yr;
        mileage = mlg;
        currentFuel = currFuel;
        fuelCapacity = fuelCap;
        fuelEfficiency = fuelEffic;
    }

}