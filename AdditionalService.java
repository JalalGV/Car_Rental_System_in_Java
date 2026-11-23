
public class AdditionalService {
	private int serviceId;
	private String serviceName;
	private double price;
	private boolean pricePerDay;
	
	
	public AdditionalService(int serviceId, String serviceName, double price, boolean pricePerDay) {
		
		this.serviceId = serviceId;
		this.serviceName = serviceName;
		this.price = price;
		this.pricePerDay = pricePerDay;
	}


	public int getServiceId() {
		return serviceId;
	}


	public String getServiceName() {
		return serviceName;
	}


	public double getPrice() {
		return price;
	}


	public boolean isPricePerDay() {
		return pricePerDay;
	}
	
	public double calculateServiceCost(int days) {
        if (pricePerDay) {
            return price * days;
        }
        return price;
    }

    public String getServiceInfo() {
        return serviceName + " - " + price + (pricePerDay ? " per day" : " one time");
    }
	
	
	
}
