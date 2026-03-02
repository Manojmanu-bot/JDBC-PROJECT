package model;

public class TrafficSignal {
	private int signalId;
    private String location;
    private String status;

    public TrafficSignal() {}

    public TrafficSignal(String location, String status) {
        this.location = location;
        this.status = status;
    }

    public int getSignalId() { return signalId; }
    public void setSignalId(int signalId) { this.signalId = signalId; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

}
