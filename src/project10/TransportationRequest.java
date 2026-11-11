package project10;

public abstract class TransportationRequest {
    public abstract void assignVehicle(Vehicle vehicle);
    public abstract void registerForTrip(String studentId);
    public abstract boolean overlapsWith(TransportationRequest otherRequest);
}
