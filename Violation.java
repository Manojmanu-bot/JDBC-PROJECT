package model;

public class Violation {

	private int violationId;
	private int vehicleId;
	private String violationType;
	private double fineAmount;

	public Violation() {
	}

	public Violation(int vehicleId, String violationType, double fineAmount) {
		this.vehicleId = vehicleId;
		this.violationType = violationType;
		this.fineAmount = fineAmount;
	}

	public int getViolationId() {
		return violationId;
	}

	public void setViolationId(int violationId) {
		this.violationId = violationId;
	}

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getViolationType() {
		return violationType;
	}

	public void setViolationType(String violationType) {
		this.violationType = violationType;
	}

	public double getFineAmount() {
		return fineAmount;
	}

	public void setFineAmount(double fineAmount) {
		this.fineAmount = fineAmount;
	}

}
