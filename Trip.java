public class Trip {
    private String tripId;
    private String routeId;
    private String vehicleId;
    private String driverId;
    private String date;
    private String time;
    private String status;
    private String[] passengerIds;
    private int passengerCount;

    public Trip() {
        this("", "", "", "", "", "", "Scheduled");
    }

    public Trip(String tripId, String routeId, String vehicleId, String driverId,
                String date, String time, String status) {
        this.tripId = tripId;
        this.routeId = routeId;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.date = date;
        this.time = time;
        this.status = status;
        passengerIds = new String[100];
        passengerCount = 0;
    }

    public Trip(Trip other) {
        this(other.tripId, other.routeId, other.vehicleId, other.driverId,
                other.date, other.time, other.status);
        for (int i = 0; i < other.passengerCount; i++) {
            passengerIds[i] = other.passengerIds[i];
        }
        passengerCount = other.passengerCount;
    }

    public String getTripId() { return tripId; }
    public String getRouteId() { return routeId; }
    public String getVehicleId() { return vehicleId; }
    public String getDriverId() { return driverId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
    public int getPassengerCount() { return passengerCount; }

    public boolean hasPassenger(String studentId) {
        for (int i = 0; i < passengerCount; i++) {
            if (passengerIds[i].equalsIgnoreCase(studentId)) return true;
        }
        return false;
    }

    public boolean addPassenger(String studentId, int capacity) {
        if (hasPassenger(studentId) || passengerCount >= capacity || passengerCount >= passengerIds.length) {
            return false;
        }
        passengerIds[passengerCount++] = studentId;
        return true;
    }

    public void setStatus(String status) { this.status = status; }

    public String passengersToFileString() {
        String result = "";
        for (int i = 0; i < passengerCount; i++) {
            if (i > 0) result += ",";
            result += passengerIds[i];
        }
        return result;
    }

    public void loadPassengers(String list) {
        if (list == null || list.isEmpty()) return;
        String[] ids = list.split(",");
        for (String id : ids) {
            if (!id.trim().isEmpty() && passengerCount < passengerIds.length) {
                passengerIds[passengerCount++] = id.trim();
            }
        }
    }

    public void displayInfo() {
        System.out.println(tripId + " | Route: " + routeId + " | Vehicle: " + vehicleId
                + " | Driver: " + driverId + " | " + date + " " + time
                + " | Passengers: " + passengerCount + " | Status: " + status);
    }

    public String toFileString() {
        return tripId + "|" + routeId + "|" + vehicleId + "|" + driverId + "|"
                + date + "|" + time + "|" + status + "|" + passengersToFileString();
    }
}
