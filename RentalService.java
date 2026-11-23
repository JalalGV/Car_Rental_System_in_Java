
public class RentalService {
	private int serviceId;
	private String serviceName;
	private String description;
	private double discountRate;
	private int minimumRentalDays;
	
	
	public RentalService(int serviceId, String serviceName, String description, double discountRate,
			int minimumRentalDays) {
		
		this.serviceId = serviceId;
		this.serviceName = serviceName;
		this.description = description;
		this.discountRate = discountRate;
		this.minimumRentalDays = minimumRentalDays;
	}


	public int getServiceId() {
		return serviceId;
	}


	public String getServiceName() {
		return serviceName;
	}


	public String getDescription() {
		return description;
	}


	public double getDiscountRate() {
		return discountRate;
	}


	public int getMinimumRentalDays() {
		return minimumRentalDays;
	}
	
	
	public boolean isEligible(int days) {
		if (days >= minimumRentalDays) {
			return true;
		}
		return false;
	}
	
	public double calculateDiscount(double amount) {
		
		return amount* discountRate;
	}


	public String getServiceInfo() {
        return serviceName + " - " + description
                + " (" + (discountRate * 100) + "% off, min " + minimumRentalDays + " days)";
    }
	
	
	
}
